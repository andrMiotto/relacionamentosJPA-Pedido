package weg.senai.crudPedido.mapper;

import jakarta.persistence.Column;
import org.springframework.stereotype.Component;
import weg.senai.crudPedido.dto.itemPedido.ItemPedidoRequest;
import weg.senai.crudPedido.dto.itemPedido.ItemPedidoResponse;
import weg.senai.crudPedido.model.ItemPedido;
@Component
public class ItemPedidoMapper {


    public ItemPedido paraResposta(ItemPedidoRequest itemPedidoRequest) {
        return new ItemPedido(itemPedidoRequest.nome());
    }


    public ItemPedidoResponse paraDTO(ItemPedido itemPedido) {
        return new ItemPedidoResponse(itemPedido.getId(), itemPedido.getNomeItem(), itemPedido.getPedido().getId());
    }

}
