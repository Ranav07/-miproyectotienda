package com.tienda.miproyectotienda.service;

import com.tienda.miproyectotienda.model.*;
import com.tienda.miproyectotienda.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private DetallePedidoRepository detallePedidoRepository;

    @Autowired
    private InstrumentoService instrumentoService;

    @Transactional
    public Pedido crearPedido(Usuario usuario, List<Map<String, Object>> items) {
        Pedido pedido = new Pedido();
        pedido.setFecha(LocalDateTime.now());
        pedido.setEstado("PENDIENTE");
        pedido.setUsuario(usuario);

        double total = 0;

        for (Map<String, Object> item : items) {
            Long instrumentoId = Long.valueOf(item.get("id").toString());
            int cantidad = Integer.parseInt(item.get("cantidad").toString());

            Instrumento instrumento = instrumentoService.obtenerPorId(instrumentoId);
            if (instrumento == null) continue;

            if (instrumento.getStock() < cantidad) continue;

            instrumento.setStock(instrumento.getStock() - cantidad);
            instrumentoService.guardar(instrumento);

            DetallePedido detalle = new DetallePedido();
            detalle.setCantidad(cantidad);
            detalle.setPrecioUnitario(instrumento.getPrecio());
            detalle.setPedido(pedido);
            detalle.setInstrumento(instrumento);

            pedido.getDetalles().add(detalle);
            total += instrumento.getPrecio() * cantidad;
        }

        pedido.setTotal(total);
        return pedidoRepository.save(pedido);
    }

    public List<Pedido> obtenerPorUsuario(Long usuarioId) {
        return pedidoRepository.findByUsuarioIdOrderByFechaDesc(usuarioId);
    }

    public Pedido obtenerPorId(Long id) {
        return pedidoRepository.findById(id).orElse(null);
    }
}
