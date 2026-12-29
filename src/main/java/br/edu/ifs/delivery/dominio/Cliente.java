package main.java.br.edu.ifs.delivery.dominio;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Cliente {
    private String nomeCompleto;
    private String dataNascimento;
    private String email;
    private Genero genero;
    private String cpf;
    ArrayList<Endereco> enderecos;
    DateTimeFormatter nascimentoFormatado = DateTimeFormatter.ofPattern(dataNascimento);
    
}

