import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num;
        do {
            System.out.println("\n--- Sistema MedPay ---");
            System.out.print("Digite a opção: ");
            System.out.println("1 - Cadastrar Usuário");
            System.out.println("0 - Sair");


            num = input.nextInt();

            switch (num) {
                case 1:
                    CadastroUsuarios sistema = new CadastroUsuarios("", "", "", "", "", "", 0, "");
                    sistema.Cadastrar();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (num != 0);

        input.close();
    }
}