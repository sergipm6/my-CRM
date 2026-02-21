package com.sergi.mi_crm.service;

import com.sergi.mi_crm.model.Pedido;
import com.sergi.mi_crm.model.Producto;
import com.sergi.mi_crm.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate; // CAMBIADO: LocalDateTime -> LocalDate
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository){
        this.pedidoRepository = pedidoRepository;
    }

    public List<Pedido> findAll(){
        return pedidoRepository.findAll();
    }

    public Optional<Pedido> findById(Long id){
        return  pedidoRepository.findById(id);
    }

    public void save(Pedido pedido) {

        if (pedido.getDetalles() != null && !pedido.getDetalles().isEmpty()) {
            double sumaTotal = pedido.getDetalles().stream()
                    .mapToDouble(d -> d.getPrecioUnitario() * d.getCantidad())
                    .sum();

            // Aplicar descuento si existe (Lógica de negocio)
            double dto = (pedido.getDescuentoPorcentaje() != null) ? pedido.getDescuentoPorcentaje() : 0;
            pedido.setTotal(sumaTotal * (1 - (dto / 100)));

            for (var detalle : pedido.getDetalles()) {
                Producto prod = detalle.getProducto();
                int nuevaCantidad = prod.getStock() - detalle.getCantidad();

                if (nuevaCantidad < 0) {
                    throw new RuntimeException("No hay suficiente stock para: " + prod.getNombre());
                }
                prod.setStock(nuevaCantidad);
            }
        } else {
            pedido.setTotal(0.0);
        }

        // CORRECCIÓN AQUÍ: Usar LocalDate para que coincida con el controlador
        if (pedido.getFecha() == null) {
            pedido.setFecha(LocalDate.now());
        }

        pedidoRepository.save(pedido);
    }

    public void deleteById(Long id){
        pedidoRepository.deleteById(id);
    }
}