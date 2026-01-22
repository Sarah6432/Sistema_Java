import java.util.ArrayList;
import java.util.Scanner;

public class PainelPaciente {
    private final ArrayList<PainelMedico> itensMarcados = new ArrayList<>();

    public void exibirMenuPaciente(Scanner sc, GerenciadorUsuarios gerenciador) {
        int opcao;
        do {
            System.out.println("\n--- 🏥 PAINEL DO PACIENTE ---");
            System.out.println("1. Ver Serviços/Medicamentos Disponíveis");
            System.out.println("2. Marcar/Escolher Novo Serviço");
            System.out.println("3. Ver Meus Serviços Marcados");
            System.out.println("4. Desmarcar/Remover Serviço");
            System.out.println("0. Voltar");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (Exception e) { opcao = -1; }

            switch (opcao) {
                case 1 -> gerenciador.listarServicos();
                case 2 -> marcarServico(sc, gerenciador);
                case 3 -> listarMarcados();
                case 4 -> desmarcarServico(sc);
                case 0 -> System.out.println("Saindo do painel do paciente...");
                default -> System.out.println("⚠️ Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void marcarServico(Scanner sc, GerenciadorUsuarios gerenciador) {
        gerenciador.listarServicos();
        System.out.print("\nDigite o número do serviço/medicamento que deseja marcar: ");
        int index = Integer.parseInt(sc.nextLine());

        ArrayList<PainelMedico> disponiveis = gerenciador.getListaServicosMedicamentos();

        if (index >= 0 && index < disponiveis.size()) {
            itensMarcados.add(disponiveis.get(index));
            System.out.println("✅ Item marcado com sucesso!");
        } else {
            System.out.println("❌ Opção inválida.");
        }
    }

    private void listarMarcados() {
        System.out.println("\n--- 📝 SEUS SERVIÇOS AGENDADOS ---");
        if (itensMarcados.isEmpty()) {
            System.out.println("Você ainda não marcou nenhum serviço.");
        } else {
            double total = 0;
            for (int i = 0; i < itensMarcados.size(); i++) {
                System.out.println(i + " - " + itensMarcados.get(i));
                total += itensMarcados.get(i).getPreco();
            }
            System.out.printf("VALOR TOTAL ACUMULADO: R$ %.2f\n", total);
        }
    }

    private void desmarcarServico(Scanner sc) {
        listarMarcados();
        if (itensMarcados.isEmpty()) return;

        System.out.print("\nDigite o índice do serviço que deseja desmarcar: ");
        int index = Integer.parseInt(sc.nextLine());

        if (index >= 0 && index < itensMarcados.size()) {
            itensMarcados.remove(index);
            System.out.println("✅ Serviço desmarcado com sucesso.");
        } else {
            System.out.println("❌ Índice inválido.");
        }
    }
}