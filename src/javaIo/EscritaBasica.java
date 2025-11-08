package javaIo;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class EscritaBasica {
    public static void main(String[] args) throws IOException {
        String conteudo = "Hoje aprendemos sobre Java IO";

        File aulaFile = new File("aula-java-nio.txt");

        FileOutputStream output = new FileOutputStream(aulaFile);

        char[] caracteres = conteudo.toCharArray();
        int x = 0;

        while(x < conteudo.length()) {
            output.write(caracteres[x++]);
        }



    }

}
