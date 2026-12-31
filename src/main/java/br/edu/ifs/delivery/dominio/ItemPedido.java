package main.java.br.edu.ifs.delivery.dominio;

public class ItemPedido {
    private Cardapio item;
    private int quantidade;

    public Cardapio getItem() {
        return this.item;
    }
    
    public ItemPedido(Cardapio item, int quantidade) {
        if(item == null) throw new IllegalArgumentException("Item invalido");
        if(quantidade <= 0) throw new IllegalArgumentException("Quantidade do item invalida");
        this.item = item;   
        this.quantidade = quantidade;
    }

    public void alterarQuantidade(int quantidade) {
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade invalida");
        this.quantidade = quantidade;
    }

    


}
