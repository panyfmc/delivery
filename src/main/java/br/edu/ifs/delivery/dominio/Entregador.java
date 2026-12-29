package main.java.br.edu.ifs.delivery.dominio;

public class Entregador extends Id {
    private String nome;
    private Genero genero;
    private String cnh;
    private String placaVeiculo;
    private Veiculo tipoVeiculo;

    public Entregador(String nome, Genero genero, String cnh, String placaVeiculo, Veiculo tipoVeiculo) {
        this.nome = nome;
        this.genero = genero;
        this.cnh = cnh;
        this.placaVeiculo = placaVeiculo;
        this.tipoVeiculo = tipoVeiculo;
        super("entreg");
    }
}
