import java.util.List;

public class Relatorios {

    public static void listarUsuarios(List<Usuario> usuarios) {
        System.out.println("\n📋 LISTA DE USUÁRIOS CADASTRADOS");
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        for (Usuario u : usuarios) {
            System.out.println(
                    "Nome: " + u.getNome() +
                            " | Tipo: " + u.getTipo() +
                            " | CPF: " + u.getCpf()
            );
        }
    }

    public static void listarServicos(List<PainelMedico> servicos) {
        System.out.println("\n📋 LISTA DE SERVIÇOS / MEDICAMENTOS");

        if (servicos.isEmpty()) {
            System.out.println("Nenhum item cadastrado.");
            return;
        }

        for (PainelMedico p : servicos) {
            System.out.println(
                    "Nome: " + p.getNome() +
                            " | Tipo: " + p.getTipo() +
                            " | Preço: R$ " + p.getPreco()
            );
        }
    }

    public static void listarAgendamentosPaciente(Paciente paciente) {
        System.out.println("\n📋 AGENDAMENTOS DO PACIENTE: " + paciente.getNome());

        if (paciente.getServicosAgendados().isEmpty()) {
            System.out.println("Nenhum agendamento encontrado.");
            return;
        }

        for (PainelMedico p : paciente.getServicosAgendados()) {
            System.out.println(
                    "Item: " + p.getNome() +
                            " | Tipo: " + p.getTipo() +
                            " | Preço: R$ " + p.getPreco()
            );
        }
    }
}
