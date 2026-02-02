import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GerenciadorUsuarios gerenciador = new GerenciadorUsuarios();
        PainelFuncionario painelFunc = new PainelFuncionario();
        int opcao;

        do {
            System.out.println("\n--- SISTEMA MEDServicePAY ---");

            if (gerenciador.getUsuarioLogado() == null) {
                System.out.println("1 - Criar Conta");
                System.out.println("2 - Fazer Login");
                System.out.println("0 - Sair");
            } else {
                Usuario logado = gerenciador.getUsuarioLogado();
                System.out.println("Logado como: " + logado.getNome() + " [" + logado.getTipo() + "]");

                if (logado.getTipo().equalsIgnoreCase("Médico")) {
                    System.out.println("3 - Gerenciar Painel (Serviços/Preços)");
                    System.out.println("4 - Atender Paciente (Lançar Serviços/Medicamentos)");
                    System.out.println("5 - Relatório de usuários");
                    System.out.println("6 - Relatório de serviços/medicamentos");

                } else {
                    System.out.println("3 - Ver Meus Serviços/Extrato");
                }

                System.out.println("7 - Logout");
                System.out.println("0 - Fechar Sistema");
            }

            System.out.print("\nEscolha: ");
            try {
                opcao = Integer.parseInt(input.nextLine());
            } catch (Exception e) { opcao = -1; }

            switch (opcao) {
                case 1 -> gerenciador.executarCadastro();
                case 2 -> gerenciador.fazerLogin();
                case 3 -> {
                    if (gerenciador.getUsuarioLogado() != null) {
                        if (gerenciador.getUsuarioLogado().getTipo().equalsIgnoreCase("Médico")) {
                            gerenciador.gerenciarPainel(input);
                        } else {
                            System.out.println("\n--- MEUS AGENDAMENTOS ---");
                            ArrayList<PainelMedico> meusItens = gerenciador.getUsuarioLogado().getServicosAgendados();
                            if (meusItens.isEmpty()) {
                                System.out.println("Você não possui serviços marcados.");
                            } else {
                                double total = 0;
                                for (PainelMedico p : meusItens) {
                                    System.out.println("- " + p);
                                    total += p.getPreco();
                                }
                                System.out.printf("Total a pagar: R$ %.2f\n", total);
                            }
                        }
                    }
                }
                case 4 -> {
                    if (gerenciador.getUsuarioLogado() != null && gerenciador.getUsuarioLogado().getTipo().equalsIgnoreCase("Médico")) {
                        painelFunc.exibirMenu(input, gerenciador);
                    }
                }
                case 5 -> gerenciador.gerarRelatorioUsuarios();
                case 6 -> gerenciador.gerarRelatorioServicos();
                case 7 -> gerenciador.logout();
                case 0 -> {
                    if (gerenciador.getUsuarioLogado() != null) {
                        LoggerSistema.registrar(
                                gerenciador.getUsuarioLogado().getNome(),
                                "Encerramento do sistema"
                        );
                    }
                    System.out.println("Até logo!");
                }
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        input.close();
    }
}