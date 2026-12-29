package main.java.br.edu.ifs.delivery.dominio;

public class Endereco {
    private String endereco;
    private String numero;
    private String bairro;
    private String cep;
    private String ptoReferencia;

    public Endereco(String endereco, String numero, String bairro, String cep, String ptoReferencia) {
        this.endereco = endereco;
        this.numero = numero;
        this.bairro = bairro;
        this.cep = cep;
        this.ptoReferencia = ptoReferencia;
    }
}
