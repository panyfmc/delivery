package main.java.br.edu.ifs.delivery.dominio;
import java.util.ArrayList;

public class Restaurante extends Id {
    private String nome;
    private double taxaEntrega;
    private ArrayList<Cardapio> cardapioRestaurante;

    public void setCardapio(Cardapio cardapio) {
        cardapioRestaurante.add(cardapio);
    }
    public Restaurante(String nome, double valorEntrega) {
        if(nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome do Restaurante invalido");
        if(valorEntrega < 0) throw new IllegalArgumentException("A taxa de entrega nao pode ser negativa");
        this.nome = nome;
        this.taxaEntrega = valorEntrega;
        this.cardapioRestaurante = new ArrayList<>();
        super("restau");
    }
}