package com.sergi.mi_crm.controller;

import com.sergi.mi_crm.model.Pedido;
import com.sergi.mi_crm.service.PedidoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

        //Read (GET)
    @GetMapping
    public List<Pedido> getAll() {
        return pedidoService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Pedido> getPedidoById(@PathVariable Long id) {
        return pedidoService.findById(id);
    }

    //Create (POST)
    @PostMapping
    public Pedido create(@RequestBody Pedido pedido) {
        return pedidoService.save(pedido);
    }

    //Update (PUT)
    @PutMapping("/{id}")
    public Pedido update(@PathVariable Long id, @RequestBody Pedido req) {
        Pedido existente = pedidoService.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
        existente.setDescripcion(req.getDescripcion());
        existente.setFecha(req.getFecha() != null ? req.getFecha() : existente.getFecha());
        existente.setTotal(req.getTotal() != null ? req.getTotal() : existente.getTotal());


        return pedidoService.save(existente);
    }


    ///Delete (DELETE)
    @DeleteMapping("(/{id}")
    public void delete(@PathVariable Long id){
        pedidoService.deleteById(id);
    }
}
