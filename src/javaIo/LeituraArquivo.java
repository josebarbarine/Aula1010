package javaIo;

import java.io.FileInputStream;
import java.io.IOException;

public class LeituraArquivo {
    public static void main(String[] args) throws IOException {
        FileInputStream input = new FileInputStream("aula-java-otimizado.txt");
        int dado;

        while ((dado = input.read()) != -1) {
            System.out.print((char) dado);
        }
        input.close();
    }
}
