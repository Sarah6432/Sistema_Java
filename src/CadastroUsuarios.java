import java.util.Scanner;

public class CadastroUsuarios {
    String nome;
    String sobrenome;
    String cpf;
    String rg;
    String email;
    String senha;
    int telefone;
    String tipoUsuario;

    public CadastroUsuarios(String nome, String sobrenome, String cpf, String rg, String email, String senha, int telefone, String tipoUsuario) {
      this.nome = nome;
      this.sobrenome = sobrenome;
      this.cpf = cpf;
      this.rg = rg;
      this.email = email;
      this.senha = senha;
      this.telefone = telefone;
      this.tipoUsuario= tipoUsuario;
    }

    void Cadastrar(){
       Scanner input = new Scanner(System.in);
       String resp;
       do{
            System.out.println("Digite seus Dados: ");
            System.out.println("Nome: ");
            this.nome = input.nextLine();
            System.out.println("Sobrenome: ");
            this.sobrenome = input.nextLine();
            System.out.println("CPF: ");
            this.cpf = input.nextLine();
            System.out.println("RG: ");
            this.rg = input.nextLine();
            System.out.println("Email: ");
            this.email = input.nextLine();
            System.out.println("Senha: ");
            this.senha = input.nextLine();
            System.out.println("Telefone: ");
            this.telefone = input.nextInt();
            input.nextLine();
            System.out.println("Tipo Usuario: ");
            this.tipoUsuario = input.nextLine();
            System.out.println("Deseja finalizar o cadastro? (S/N)");
            resp = input.nextLine();
        }while(resp.equals("N"));
    }
}
