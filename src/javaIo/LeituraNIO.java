package javaIo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class LeituraNIO {
    public static void main(String[] args) throws IOException {
        Path origem = Paths.get("aula-java-otimizado.txt");
        Path destino = Paths.get("aula-java-nio-copy.txt");

        byte [] bytesArquivo = Files.readAllBytes(origem);
        String conteudo = new String(bytesArquivo);

        conteudo += "\n\n-- Esta é uma cópia modificada do arquivo original --";

        bytesArquivo = conteudo.getBytes();

        System.out.println(conteudo);

        Files.write(destino, bytesArquivo);
        System.out.println("Arquivo copiado para: " + destino.toAbsolutePath());

    }
}
