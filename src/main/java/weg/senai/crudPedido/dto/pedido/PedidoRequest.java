package weg.senai.crudPedido.dto.pedido;

import java.sql.Date;
import java.time.LocalDate;

public record PedidoRequest(
        LocalDate dataGeracao,
        Date dataEntrega

) {
}
