package weg.senai.crudPedido.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "item_pedido")
public class ItemPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    private String nomeItem;

    @ManyToOne
    private Pedido pedido;

    public ItemPedido(String nomeItem) {
        this.nomeItem = nomeItem;
    }


    public long getId() {
        return id;
    }

    public String getNomeItem() {
        return nomeItem;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setNomeItem(String nomeItem) {
        this.nomeItem = nomeItem;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
}
