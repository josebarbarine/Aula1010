package javaIo;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;

class Cadastro {
    String nome, sexo, telefone, dataNascimento;
    double valorSugerido;
    boolean cliente;

public Cadastro(String nome, String sexo, String telefone, String dataNascimento, double valor, boolean cliente) {
    this.nome = nome;
    this.sexo = sexo;
    this.telefone = telefone;
    this.dataNascimento = dataNascimento;
    this.valorSugerido = valor;
    this.cliente = cliente;
    }
}

public class LayoutDelimitado {
    public static void main(String[] args) throws IOException {
        List<Cadastro> cadastros = List.of(
                new Cadastro("Joemia Giron Lyrio Monnerat", "F", "83214783", "1932-10-10", 35.0, false),
                new Cadastro("Cristiano Ronaldo dos Santos Aveiro", "M", "41991193232", "1989-05-10", 35.0, true));

        Path arquivo = Paths.get("cadastros.csv");
        StringBuilder conteudo = new StringBuilder();


        for (Cadastro c : cadastros) {
            conteudo.append(c.nome).append(";")
                    .append(c.sexo).append(";")
                    .append(c.telefone).append(";")
                    .append(c.dataNascimento).append(";")
                    .append(c.valorSugerido).append(";")
                    .append(c.cliente).append(System.lineSeparator());
        }
        Files.write(arquivo, conteudo.toString().getBytes(StandardCharsets.UTF_8));
        System.out.println("Arquivo CSV criado: " + arquivo.toAbsolutePath());
    }
}
