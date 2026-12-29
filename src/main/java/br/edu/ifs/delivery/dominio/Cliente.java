package main.java.br.edu.ifs.delivery.dominio;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Cliente extends Id {
    private String nomeCompleto;
    private LocalDate dataNascimento;
    private String email;
    private Genero genero;
    private String cpf;
    private ArrayList<Endereco> enderecos;
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public void setEndereco(Endereco endereco) {
        enderecos.add(endereco);
    }

    public String getDataNascimento() {
        return dataNascimento.format(FORMATO_DATA);
    }

    public Cliente(String nomeCompleto, LocalDate dataNascimento, String email, Genero genero, String cpf) {
        this.nomeCompleto = nomeCompleto;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.genero = genero;
        this.cpf = cpf;
        this.enderecos = new ArrayList<>();
        super("client");
    }

}

