import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggerSistema {

    private static final String ARQUIVO = "log.txt";

    public static void registrar(String usuario, String acao) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        String dataHora = LocalDateTime.now().format(formato);

        String linha = "[" + dataHora + "] " + usuario + " - " + acao;

        try (FileWriter fw = new FileWriter(ARQUIVO, true)) {
            fw.write(linha + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Erro ao gravar log.");
        }
    }
    //so pra atualizar
}

