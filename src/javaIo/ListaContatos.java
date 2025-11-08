package javaIo;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;

public class ListaContatos {

    public static void main(String[] args) throws IOException {
        Path arquivoDestino = Paths.get("contatos.csv");

        List<String> contatos = List.of(
                "(41) 99119-5252; José Gabriel",
                "(71) 7002-8922; Yudi",
                "(82) 9931-2323; Lionel Messi",
                "(45) 9921-5252; Kobe Bryat"
                    );
        StringBuilder conteudo = new StringBuilder("Telefone;Nome\n");

        for (String linha: contatos) {
            conteudo.append(linha).append(System.lineSeparator());
        }

        Files.write(
                arquivoDestino,
                conteudo.toString().getBytes(StandardCharsets.UTF_8),
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
        );

        System.out.println("Arquivo CSV criado em:" + arquivoDestino.toAbsolutePath());
    }
}
