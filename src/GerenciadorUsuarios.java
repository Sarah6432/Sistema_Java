import java.util.ArrayList;
import java.util.Scanner;

public class GerenciadorUsuarios {
    private final ArrayList<Usuario> listaDeUsuarios = new ArrayList<>();
    private final ArrayList<PainelMedico> listaServicosMedicamentos = new ArrayList<>();
    private Usuario usuarioLogado = null;

    private boolean isCpfValido(String cpf) {
        cpf = cpf.replaceAll("[^0-9]", "");
        return cpf.length() == 11 && !cpf.matches("(\\d)\\1{10}");
    }

    private boolean isEmailValido(String email) {
        return email.matches("^[\\w.-]+@[\\w.-]+\\.[a-z]{2,}$");
    }

    private boolean isSenhaForte(String senha) {
        return senha.matches("^(?=.*[0-9])(?=.*[a-zA-Z]).{8,}$");
    }

    private String lerCampoObrigatorio(Scanner sc, String nomeCampo) {
        String valor;
        while (true) {
            System.out.print(nomeCampo + ": ");
            valor = sc.nextLine().trim();
            if (!valor.isEmpty()) return valor;
            System.out.println("❌ Erro: O campo " + nomeCampo + " não pode estar vazio.");
        }
    }

    public void executarCadastro() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- Cadastro MedPay ---");
        String nome = lerCampoObrigatorio(sc, "Nome");

        String cpf;
        while (true) {
            System.out.print("CPF (11 dígitos): ");
            cpf = sc.nextLine();
            if (isCpfValido(cpf)) break;
            System.out.println("❌ CPF Inválido!");
        }

        String email;
        while (true) {
            email = lerCampoObrigatorio(sc, "Email");
            if (isEmailValido(email)) break;
            System.out.println("❌ E-mail inválido!");
        }

        String senha;
        while (true) {
            senha = lerCampoObrigatorio(sc, "Senha (min. 8 caracteres, letras e números)");
            if (isSenhaForte(senha)) break;
            System.out.println("❌ Senha fraca!");
        }

        String tipo = lerCampoObrigatorio(sc, "Tipo (Médico/Paciente)");
        listaDeUsuarios.add(new Usuario(nome, email, senha, tipo, cpf));

        LoggerSistema.registrar(
                "SISTEMA",
                "Cadastro de usuário: " + nome + " (" + tipo + ")"
        );

        System.out.println("✅ Cadastro realizado com sucesso!");

    }

    public void fazerLogin() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- Login ---");
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Senha: "); String senha = sc.nextLine();

        for (Usuario u : listaDeUsuarios) {
            if (u.getEmail().equalsIgnoreCase(email) && u.getSenha().equals(senha)) {
                usuarioLogado = u;

                LoggerSistema.registrar(
                        u.getNome(),
                        "Login no sistema"
                );

                System.out.println("🔓 Login realizado! Bem-vindo(a), " + u.getNome());
                return;

            }
        }
        System.out.println("❌ Usuário não encontrado ou senha incorreta.");
    }

    public void logout() {
        if (usuarioLogado != null) {
            LoggerSistema.registrar(
                    usuarioLogado.getNome(),
                    "Logout do sistema"
            );
        }
        usuarioLogado = null;
        System.out.println("Sessão finalizada.");
    }

    public Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    public void gerenciarPainel(Scanner sc) {
        int opcao;
        do {
            System.out.println("\n--- Menu de Gestão Médica ---");
            System.out.println("1. Adicionar Serviço");
            System.out.println("2. Adicionar Medicamento");
            System.out.println("3. Listar Itens (Editar Preço)");
            System.out.println("4. Excluir Item (Serviço/Medicamento)");
            System.out.println("5. Excluir Paciente/Usuário");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (Exception e) { opcao = -1; }

            switch (opcao) {
                case 1 -> adicionarItem(sc, "Serviço");
                case 2 -> adicionarItem(sc, "Medicamento");
                case 3 -> editarItem(sc);
                case 4 -> excluirItem(sc);
                case 5 -> listarEExcluirUsuario(sc);
                case 0 -> System.out.println("Saindo do painel...");
                default -> System.out.println("⚠️ Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void adicionarItem(Scanner sc, String tipo) {
        System.out.println("\n--- Cadastrar " + tipo + " ---");
        String nome = lerCampoObrigatorio(sc, "Nome do " + tipo);
        System.out.print("Preço: ");
        double preco = Double.parseDouble(sc.nextLine());

        listaServicosMedicamentos.add(new PainelMedico(nome, preco, tipo));

        LoggerSistema.registrar(
                usuarioLogado.getNome(),
                "Cadastro de " + tipo + ": " + nome
        );

        System.out.println("✅ " + tipo + " adicionado!");
    }

    public void listarServicos() {
        System.out.println("\n--- Itens no Painel ---");
        if (listaServicosMedicamentos.isEmpty()) {
            System.out.println("Nenhum item cadastrado.");
        } else {
            for (int i = 0; i < listaServicosMedicamentos.size(); i++) {
                System.out.println(i + " - " + listaServicosMedicamentos.get(i));
            }
        }
    }

    private void editarItem(Scanner sc) {
        listarServicos();
        if (listaServicosMedicamentos.isEmpty()) return;

        System.out.print("Informe o índice do item para editar o preço: ");
        int i = Integer.parseInt(sc.nextLine());

        if (i >= 0 && i < listaServicosMedicamentos.size()) {
            System.out.print("Novo preço: ");
            double novoPreco = Double.parseDouble(sc.nextLine());
            listaServicosMedicamentos.get(i).setPreco(novoPreco);

            LoggerSistema.registrar(
                    usuarioLogado.getNome(),
                    "Alteração de preço do item: " + listaServicosMedicamentos.get(i).getNome()
            );

            System.out.println("✅ Preço atualizado!");
        } else {
            System.out.println("❌ Índice inválido.");
        }
    }

    private void excluirItem(Scanner sc) {
        listarServicos();
        if (listaServicosMedicamentos.isEmpty()) return;

        System.out.print("Informe o índice para excluir: ");
        int i = Integer.parseInt(sc.nextLine());

        if (i >= 0 && i < listaServicosMedicamentos.size()) {
            String nomeItem = listaServicosMedicamentos.get(i).getNome();
            listaServicosMedicamentos.remove(i);

            LoggerSistema.registrar(
                    usuarioLogado.getNome(),
                    "Remoção de item: " + nomeItem
            );


            System.out.println("✅ Item removido com sucesso.");
        }
    }

    private void listarEExcluirUsuario(Scanner sc) {
        System.out.println("\n--- Lista de Usuários do Sistema ---");
        for (int i = 0; i < listaDeUsuarios.size(); i++) {
            Usuario u = listaDeUsuarios.get(i);
            System.out.println(i + " - [" + u.getTipo() + "] " + u.getNome() + " | CPF: " + u.getCpf());
        }

        System.out.print("Índice do usuário para remover: ");
        int i = Integer.parseInt(sc.nextLine());

        if (i >= 0 && i < listaDeUsuarios.size()) {
            Usuario removido = listaDeUsuarios.get(i);
            listaDeUsuarios.remove(i);

            LoggerSistema.registrar(
                    usuarioLogado.getNome(),
                    "Remoção de usuário: " + removido.getNome()
            );

            System.out.println("✅ Usuário removido!");
        }
    }
    public ArrayList<PainelMedico> getListaServicosMedicamentos() {
        return listaServicosMedicamentos;
    }
    public ArrayList<Usuario> getListaDeUsuarios() {
        return listaDeUsuarios;
    }

    public void gerarRelatorioUsuarios() {
        Relatorios.listarUsuarios(listaDeUsuarios);

        LoggerSistema.registrar(
                usuarioLogado != null ? usuarioLogado.getNome() : "SISTEMA",
                "Geração de relatório de usuários"
        );
    }

    public void gerarRelatorioServicos() {
        Relatorios.listarServicos(listaServicosMedicamentos);

        LoggerSistema.registrar(
                usuarioLogado != null ? usuarioLogado.getNome() : "SISTEMA",
                "Geração de relatório de serviços/medicamentos"
        );
    }
    public ArrayList<Usuario> getListaUsuarios() {
        return listaDeUsuarios;
    }


}