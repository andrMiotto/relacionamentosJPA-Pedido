package weg.senai.crudPedido.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import weg.senai.crudPedido.model.Pedido;


@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
