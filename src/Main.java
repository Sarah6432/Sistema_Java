import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GerenciadorUsuarios gerenciador = new GerenciadorUsuarios();
        int opcao;

        do {
            System.out.println("\n--- SISTEMA MEDPAY ---");

            if (gerenciador.getUsuarioLogado() == null) {
                System.out.println("1 - Não possuo conta (Cadastrar)");
                System.out.println("2 - Fazer Login");
                System.out.println("0 - Sair");
            } else {
                System.out.println("Bem-vindo(a), " + gerenciador.getUsuarioLogado().getNome() + "!");

                if (gerenciador.getUsuarioLogado().getTipo().equalsIgnoreCase("Médico")) {
                    System.out.println("3 - Acessar Painel Médico (Serviços/Pacientes)");
                } else {
                    System.out.println("3 - Acessar Painel Financeiro (Pacientes)");
                }

                System.out.println("4 - Logout (Sair da conta)");
                System.out.println("0 - Fechar Sistema");
            }

            System.out.print("\nEscolha uma opção: ");
            try {
                opcao = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            switch (opcao) {
                case 1:
                    gerenciador.executarCadastro();
                    break;
                case 2:
                    gerenciador.fazerLogin();
                    break;
                case 3:
                    if (gerenciador.getUsuarioLogado() != null) {
                        if (gerenciador.getUsuarioLogado().getTipo().equalsIgnoreCase("Médico")) {
                            gerenciador.gerenciarPainel(input);
                        } else {
                            PainelPaciente painelP = new PainelPaciente();
                            painelP.exibirMenuPaciente(input, gerenciador);
                        }
                    } else {
                        System.out.println("❌ Erro: Você precisa estar logado!");
                    }
                    break;
                case 4:
                    gerenciador.logout();
                    break;
                case 0:
                    System.out.println("Encerrando MedPay. Até logo!");
                    break;
                default:
                    System.out.println("⚠️ Opção inválida!");
            }
        } while (opcao != 0);

        input.close();
    }
}