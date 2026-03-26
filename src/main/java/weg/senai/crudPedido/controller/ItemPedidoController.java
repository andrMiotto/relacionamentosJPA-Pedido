package weg.senai.crudPedido.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import weg.senai.crudPedido.dto.itemPedido.ItemPedidoRequest;
import weg.senai.crudPedido.dto.itemPedido.ItemPedidoResponse;
import weg.senai.crudPedido.dto.pedido.PedidoRequest;
import weg.senai.crudPedido.dto.pedido.PedidoResponse;
import weg.senai.crudPedido.service.ItemPedidoService;
import weg.senai.crudPedido.service.PedidoService;

@RestController
@RequestMapping("/item_pedido")
public class ItemPedidoController {

    private final ItemPedidoService itemPedidoService;

    public ItemPedidoController(ItemPedidoService itemPedidoService) {
        this.itemPedidoService = itemPedidoService;
    }

    @PostMapping("/register")
    public ItemPedidoResponse create(@RequestBody ItemPedidoRequest itemPedido) {
        return itemPedidoService.create(itemPedido);

    }

}
