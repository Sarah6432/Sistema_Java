import java.util.ArrayList;
import java.util.Scanner;

public class PainelFuncionario {

    public void exibirMenu(Scanner sc, GerenciadorUsuarios gerenciador) {
        Usuario pacienteAlvo = escolherPaciente(sc, gerenciador);
        if (pacienteAlvo == null) return;

        int opcao;
        do {
            System.out.println("\n--- 🛠️ GESTÃO DE ATENDIMENTO: " + pacienteAlvo.getNome() + " ---");
            System.out.println("1. Marcar Serviço/Medicamento para este paciente");
            System.out.println("2. Ver serviços marcados deste paciente");
            System.out.println("3. Desmarcar serviço");
            System.out.println("4. Relatorio de agendamentos");
            System.out.println("0. Escolher outro paciente / Voltar");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (Exception e) { opcao = -1; }

            switch (opcao) {
                case 1 -> marcarParaPaciente(sc, gerenciador, pacienteAlvo);
                case 2 -> listarMarcados(pacienteAlvo);
                case 3 -> desmarcarParaPaciente(sc, pacienteAlvo);
                case 4 -> {
                    System.out.print("Digite o nome do paciente: ");
                    String nomePaciente = sc.nextLine();

                    Usuario paciente = buscarPacientePorNome(nomePaciente, gerenciador);

                    if (paciente != null) {

                        System.out.println("\n📋 AGENDAMENTOS DO PACIENTE: " + paciente.getNome());

                        if (paciente.getServicosAgendados().isEmpty()) {
                            System.out.println("Nenhum agendamento encontrado.");
                        } else {
                            for (PainelMedico p : paciente.getServicosAgendados()) {
                                System.out.println(
                                        "Item: " + p.getNome() +
                                                " | Tipo: " + p.getTipo() +
                                                " | Preço: R$ " + p.getPreco()
                                );
                            }
                        }

                        LoggerSistema.registrar(
                                gerenciador.getUsuarioLogado().getNome(),
                                "Geração de relatório de agendamentos do paciente " + paciente.getNome()
                        );

                    } else {
                        System.out.println("Paciente não encontrado.");
                    }
                }






                case 0 -> System.out.println("Saindo do atendimento atual...");
                default -> System.out.println("⚠️ Opção inválida.");
            }
        } while (opcao != 0);
    }

    private Usuario escolherPaciente(Scanner sc, GerenciadorUsuarios gerenciador) {
        System.out.println("\n--- Selecione o Paciente para Atendimento ---");
        ArrayList<Usuario> usuarios = gerenciador.getListaDeUsuarios();

        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getTipo().equalsIgnoreCase("Paciente")) {
                System.out.println(i + " - " + usuarios.get(i).getNome() + " (CPF: " + usuarios.get(i).getCpf() + ")");
            }
        }
        System.out.print("Digite o índice do paciente (ou -1 para cancelar): ");
        int index = Integer.parseInt(sc.nextLine());

        if (index >= 0 && index < usuarios.size()) {
            return usuarios.get(index);
        }
        return null;
    }

    private void marcarParaPaciente(Scanner sc, GerenciadorUsuarios gerenciador, Usuario paciente) {
        gerenciador.listarServicos();
        System.out.print("\nNúmero do item para adicionar ao paciente: ");
        int index = Integer.parseInt(sc.nextLine());

        ArrayList<PainelMedico> disponiveis = gerenciador.getListaServicosMedicamentos();

        if (index >= 0 && index < disponiveis.size()) {
            paciente.getServicosAgendados().add(disponiveis.get(index));

            LoggerSistema.registrar(
                    gerenciador.getUsuarioLogado().getNome(),
                    "Agendamento de " + disponiveis.get(index).getNome() +
                            " para paciente " + paciente.getNome()
            );

            System.out.println("✅ Item adicionado ao prontuário de " + paciente.getNome());
        }
    }

    private void listarMarcados(Usuario paciente) {
        System.out.println("\n--- 📝 ITENS AGENDADOS PARA: " + paciente.getNome() + " ---");
        ArrayList<PainelMedico> itens = paciente.getServicosAgendados();
        if (itens.isEmpty()) {
            System.out.println("Nenhum item marcado.");
        } else {
            double total = 0;
            for (int i = 0; i < itens.size(); i++) {
                System.out.println(i + " - " + itens.get(i));
                total += itens.get(i).getPreco();
            }
            System.out.printf("TOTAL A PAGAR: R$ %.2f\n", total);
        }
    }

    private void desmarcarParaPaciente(Scanner sc, Usuario paciente) {
        listarMarcados(paciente);
        if (paciente.getServicosAgendados().isEmpty()) return;

        System.out.print("Índice para remover: ");
        int index = Integer.parseInt(sc.nextLine());

        if (index >= 0 && index < paciente.getServicosAgendados().size()) {
            String nomeItem = paciente.getServicosAgendados().get(index).getNome();
            paciente.getServicosAgendados().remove(index);

            LoggerSistema.registrar(
                    "SISTEMA",
                    "Remoção de item do paciente " + paciente.getNome() +
                            ": " + nomeItem
            );

            System.out.println("✅ Item removido.");

        }
    }

    private Usuario buscarPacientePorNome(
            String nome,
            GerenciadorUsuarios gerenciador
    ) {
        for (Usuario u : gerenciador.getListaUsuarios()) {
            if (u.getTipo().equalsIgnoreCase("Paciente")
                    && u.getNome().equalsIgnoreCase(nome)) {
                return u;
            }
        }
        return null;
    }


}