package main.java.br.edu.ifs.delivery.dominio;

import java.util.ArrayList;

public class Cupom {
    private String nome;
    private double desconto;  
    private double valorMinimo;
    private long limiteUsos;
    private long quantidadeUsada;
    private ArrayList<Cliente> clientesQueUsaram = new ArrayList<>();

    public Cupom(String nome, double desconto, double valorMinimo, long limiteUsos) {
        this.nome = nome;
        this.desconto = desconto;
        this.valorMinimo = valorMinimo;
        this.limiteUsos = limiteUsos;
    }

    public boolean possuiUsosDisponiveis() {
        return quantidadeUsada < limiteUsos;
    }

    public boolean clienteUsouCupom(Cliente cliente) {
        return clientesQueUsaram.contains(cliente); 
    }

    public void registrarUsoCupom(Cliente cliente) {
        if(!possuiUsosDisponiveis()) throw new IllegalStateException("Cupom esgotado");
        if(clienteUsouCupom(cliente)) throw new IllegalStateException("Cupom ja utilizado");
        clientesQueUsaram.add(cliente);
        quantidadeUsada++;
    }
}
