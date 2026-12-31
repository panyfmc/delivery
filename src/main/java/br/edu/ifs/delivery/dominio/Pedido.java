package main.java.br.edu.ifs.delivery.dominio;
import java.util.*;

public class Pedido {
    private Restaurante restaurante;
    private Cliente cliente;
    private Endereco endereco;
    private ArrayList<ItemPedido> itens;
    private AndamentoPedido status;
    private FormaPagamento pagamento;

    public Pedido(Restaurante restaurante, Cliente cliente, Endereco endereco, FormaPagamento pagamento) {
        this.restaurante = restaurante;
        this.cliente = cliente;
        this.endereco = endereco;
        this.itens = new ArrayList<>();
        this.pagamento = pagamento;
        this.status = AndamentoPedido.CRIADO;
    }

    private void verificarStatus() {
        if (status != AndamentoPedido.CRIADO) throw new IllegalStateException("O pedido nao pode ser alterado");
    }

    public void adicionarItensPedido(Cardapio item, int quantidade) {
        verificarStatus();
        ItemPedido novoItem = new ItemPedido(item, quantidade);
        itens.add(novoItem);
    }

    public void alterarQuantidadePedido(Cardapio itemAlterar, int quantidade) {
        verificarStatus();
        Iterator<ItemPedido> it = itens.iterator();
        while(it.hasNext()) {
            ItemPedido item = it.next();
            if(item.getItem() == itemAlterar) {
                item.alterarQuantidade(quantidade);
                return;
            }
        }
        throw new IllegalArgumentException("Item nao encontrado");
    }

    public void removerItem(Cardapio itemRemove) {
        verificarStatus();
        Iterator<ItemPedido> it = itens.iterator();
        while(it.hasNext()) {
            ItemPedido item = it.next();
            if(item.getItem() == itemRemove) {
                it.remove();
                return;
            }
        }
        throw new IllegalArgumentException("Item nao encontrado");
    }

    public void confirmarPedido() {
        if(itens.isEmpty()) throw new IllegalStateException("O pedido nao possui itens para confirmar");
        this.status = AndamentoPedido.CRIADO;
    }




}
