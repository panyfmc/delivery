package main.java.br.edu.ifs.delivery.dominio;

public class Entregador extends Id {
    private String nome;
    private Genero genero;
    private String cnh;
    private String placaVeiculo;
    private Veiculo tipoVeiculo;
    private boolean disponivel;

    public Entregador(String nome, Genero genero, String cnh, String placaVeiculo, Veiculo tipoVeiculo) {
        this.nome = nome;
        this.genero = genero;
        this.cnh = cnh;
        this.placaVeiculo = placaVeiculo;
        this.tipoVeiculo = tipoVeiculo;
        super("entreg");
        this.disponivel = true;
    }

    public void alterarDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
    public boolean isDisponivel() {
        return disponivel;
    }
}
