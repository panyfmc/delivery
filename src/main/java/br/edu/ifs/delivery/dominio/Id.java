package main.java.br.edu.ifs.delivery.dominio;

import java.util.UUID;

public class Id {
    private String id;
    public Id(String prefixo) {
        this.id = prefixo + UUID.randomUUID().toString();
    }

    public void exibirId() {
        System.out.println("id: " + id);
    }
}
