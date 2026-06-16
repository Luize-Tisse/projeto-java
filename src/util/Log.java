package util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Log {
    private static final String ARQUIVO = "log/operacoes.log";
    private static final DateTimeFormatter FMT =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void registrar(String operacao, String detalhes) {
        String linha = "[" + LocalDateTime.now().format(FMT) + "] "
                     + operacao + " - " + detalhes;
        Arquivo.anexar(ARQUIVO, linha);
    }
}
