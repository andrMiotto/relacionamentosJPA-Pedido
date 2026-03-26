package weg.senai.crudPedido.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import weg.senai.crudPedido.dto.itemPedido.ItemPedidoRequest;
import weg.senai.crudPedido.dto.itemPedido.ItemPedidoResponse;
import weg.senai.crudPedido.mapper.ItemPedidoMapper;
import weg.senai.crudPedido.model.ItemPedido;
import weg.senai.crudPedido.model.Pedido;
import weg.senai.crudPedido.repository.ItemPedidoRepository;
import weg.senai.crudPedido.repository.PedidoRepository;

@Service
@RequiredArgsConstructor
public class ItemPedidoService {


    private final PedidoRepository pedidoRepository;
    private final ItemPedidoMapper itemPedidoMapper;
    private final ItemPedidoRepository itemPedidoRepository;

    public ItemPedidoResponse create(ItemPedidoRequest itemPedidoRequest) {

        Pedido pedido = pedidoRepository.findById(itemPedidoRequest.idPedido()).orElseThrow(() -> new RuntimeException("Pedido nao encontrado"));

        ItemPedido itemPedido = itemPedidoMapper.paraResposta(itemPedidoRequest);


        itemPedido.setPedido(pedido);


        return itemPedidoMapper.paraDTO(itemPedidoRepository.save(itemPedido));


    }

}
