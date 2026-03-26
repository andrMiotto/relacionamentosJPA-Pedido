package weg.senai.crudPedido.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "pedido")
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    long id;

    @Column(nullable = false)
    LocalDate dataGeracao;

    @Column(nullable = false)
    Date dataEntrega;

    @OneToMany
    private List<ItemPedido> pedidos;

    public Pedido(LocalDate dataGeracao, Date dataEntrega) {
        this.dataGeracao = dataGeracao;
        this.dataEntrega = dataEntrega;
    }

    public long getId() {
        return id;
    }

    public LocalDate getDataGeracao() {
        return dataGeracao;
    }

    public Date getDataEntrega() {
        return dataEntrega;
    }

    public List<ItemPedido> getPedidos() {
        return pedidos;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setDataGeracao(LocalDate dataGeracao) {
        this.dataGeracao = dataGeracao;
    }

    public void setDataEntrega(Date dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public void setPedidos(List<ItemPedido> pedidos) {
        this.pedidos = pedidos;
    }
}