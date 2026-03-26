package weg.senai.crudPedido.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import weg.senai.crudPedido.dto.pedido.PedidoRequest;
import weg.senai.crudPedido.dto.pedido.PedidoResponse;
import weg.senai.crudPedido.mapper.PedidoMapper;
import weg.senai.crudPedido.model.Pedido;
import weg.senai.crudPedido.repository.PedidoRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper pedidoMapper;


    public PedidoResponse create(PedidoRequest pedidoRequest) {

        Pedido pedido = pedidoMapper.paraEntidade(pedidoRequest);

        Pedido pedido2 = pedidoRepository.save(pedido);


        PedidoResponse pedidoResponse = pedidoMapper.paraDTO(pedido2);

        return pedidoResponse;

    }

    public List<PedidoResponse> listAll() {

        if (pedidoRepository.findAll().isEmpty()) {
            throw new RuntimeException("Nao existe nenhum pedido cadastrado");
        } else {
            List<Pedido> pedidos = pedidoRepository.findAll();
            List<PedidoResponse> dtos = new ArrayList<>();


            for (Pedido pedido : pedidos) {
                dtos.add(pedidoMapper.paraDTO(pedido));
            }
            return dtos;

        }

    }

    public PedidoResponse findById(Long id) {
        if (pedidoRepository.findById(id).isEmpty()) {
            throw new RuntimeException("Nao existe nenhum pedido com esse id");
        } else {
            Pedido pedido = pedidoRepository.findById(id).orElseThrow();
            PedidoResponse pedidoResponse = pedidoMapper.paraDTO(pedido);

            return pedidoResponse;
        }


    }

    public PedidoResponse update(Long id, PedidoRequest pedidoRequest) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Não existe nenhum pedido com este id"));

        pedido.setDataGeracao(pedidoRequest.dataGeracao());
        pedido.setDataEntrega(pedidoRequest.dataEntrega());

        return pedidoMapper.paraDTO(pedidoRepository.save(pedido));
    }

    public void delete(Long id) {
        if (pedidoRepository.existsById(id)) {
            pedidoRepository.deleteById(id);

        } else {
            throw new RuntimeException("Este pedido não existe");
        }
    }


}
