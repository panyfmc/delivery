package main.java.br.edu.ifs.delivery.dominio;
public class Cardapio {
    private String nome;
    private double preco;
    private boolean disponivel;

    public Cardapio(String nome, double preco) {
        if(nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome do item invalido");
        if(preco < 0) throw new IllegalArgumentException("O preco do item nao pode ser negativo");
        this.nome = nome;
        this.preco = preco; 
        this.disponivel = true;
    }
    public void alterarDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
    public boolean isDisponivel() {
        return disponivel;
    }

}
