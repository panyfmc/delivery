package main.java.br.edu.ifs.delivery.dominio;
import java.util.ArrayList;
import java.util.UUID;

public class Restaurante extends Id {
    private String nome;
    private double valorEntrega;
    private ArrayList<Cardapio> cardapioRestaurante;

    public void setCardapio(Cardapio cardapio) {
        cardapioRestaurante.add(cardapio);
    }
    public Restaurante(String nome, double valorEntrega) {
        this.nome = nome;
        this.valorEntrega = valorEntrega;
        this.cardapioRestaurante = new ArrayList<>();
        super("restau");
    }
}