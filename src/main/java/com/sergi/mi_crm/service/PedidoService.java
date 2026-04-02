package com.sergi.mi_crm.service;

import com.sergi.mi_crm.model.DetallePedido;
import com.sergi.mi_crm.model.Pedido;
import com.sergi.mi_crm.model.Producto;
import com.sergi.mi_crm.repository.PedidoRepository;
import com.sergi.mi_crm.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;
    private final ProductoService productoService;

    public PedidoService(PedidoRepository pedidoRepository,
                         ProductoRepository productoRepository, ProductoService productoService) {
        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
        this.productoService = productoService;
    }

    public List<Pedido> findAll() {
        return pedidoRepository.findAll();
    }

    public Optional<Pedido> findById(Long id) {
        return pedidoRepository.findById(id);
    }

    public void save(Pedido pedido) {
        double totalAcumulado = 0;

        for (DetallePedido d : pedido.getDetalles()) {

            Producto productoReal = productoService.findById(d.getProducto().getId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            // Validación de stock
            if (productoReal.getStock() < d.getCantidad()) {
                throw new RuntimeException("No hay suficiente stock para: " + productoReal.getNombre());
            }

            // Actualizamos stock
            productoReal.setStock(productoReal.getStock() - d.getCantidad());
            productoService.save(productoReal); // Guardamos el nuevo stock

            // Vinculamos todo
            d.setProducto(productoReal);
            d.setPrecioUnitario(productoReal.getPrecio());
            d.setPedido(pedido);

            totalAcumulado += (d.getPrecioUnitario() * d.getCantidad());
        }

        // Calculamos el total final con descuento si existe
        double dto = (pedido.getDescuentoPorcentaje() != null) ? pedido.getDescuentoPorcentaje() : 0;
        pedido.setTotal(totalAcumulado * (1 - (dto / 100)));

        if (pedido.getFecha() == null) {
            pedido.setFecha(java.time.LocalDate.now());
        }

        pedidoRepository.save(pedido);
    }

    public void deleteById(Long id) {
        pedidoRepository.deleteById(id);
    }
}