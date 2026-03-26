package weg.senai.crudPedido.mapper;

import org.springframework.stereotype.Component;
import weg.senai.crudPedido.dto.pedido.PedidoRequest;
import weg.senai.crudPedido.dto.pedido.PedidoResponse;
import weg.senai.crudPedido.model.Pedido;

import java.time.LocalDate;

@Component
public class PedidoMapper {


    public Pedido paraEntidade(PedidoRequest pedidoRequest) {
        return new Pedido(LocalDate.now(), pedidoRequest.dataEntrega());
    }


    public PedidoResponse paraDTO(Pedido pedido) {
        return new PedidoResponse(pedido.getId(), pedido.getDataGeracao(), pedido.getDataEntrega());
    }

}
