package weg.senai.crudPedido.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import weg.senai.crudPedido.dto.pedido.PedidoRequest;
import weg.senai.crudPedido.dto.pedido.PedidoResponse;
import weg.senai.crudPedido.service.PedidoService;

import java.util.List;

@RestController
@RequestMapping("/pedido")
public class PedidoController {


    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping("/register")
    public PedidoResponse create(@RequestBody PedidoRequest pedido) {
        return pedidoService.create(pedido);

    }

    @GetMapping("/list")
    public List<PedidoResponse> listAll() {
        return pedidoService.listAll();

    }


    @GetMapping("/list/{id}")
    public PedidoResponse listId(@PathVariable("id") Long id) {
        return pedidoService.findById(id);

    }

    @PutMapping("/update/{id}")
    public PedidoResponse update(@PathVariable("id") long id, @RequestBody PedidoRequest pedido) {
        return pedidoService.update(id, pedido);

    }


    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable("id") Long id) {
        pedidoService.delete(id);
    }


}
