package javaIo;

import java.io.*;

public class EscritaOtimizada {
    public static void main(String[] args) throws IOException {
        String conteudo = "Hoje aprendemos sobre Java IO de maneira otimizada";
        File arquivo = new File("aula-java-otimizado.txt");

        try (FileOutputStream output = new FileOutputStream(arquivo);
             ByteArrayOutputStream byteOutput = new ByteArrayOutputStream()) {

                 byteOutput.write(conteudo.getBytes());
                 byteOutput.writeTo(output);
             }
        System.out.println("Arquivo escrito com sucesso em: " + arquivo.getAbsolutePath());
    }
    }
