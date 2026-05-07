package com.sergi.mi_crm.controller;

import com.sergi.mi_crm.model.Producto;
import com.sergi.mi_crm.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.ui.Model;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService){
        this.productoService = productoService;
    }

    // --- VISTAS WEB (HTML) ---

    @GetMapping
    public String listarProductosWeb(Model model) {
        model.addAttribute("productos", productoService.findAll());
        return "lista-productos";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("producto", new Producto());
        return "form-producto";
    }

    // 1. MÉTODO PARA MOSTRAR EL FORMULARIO DE EDICIÓN
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model, RedirectAttributes redirectAttrs) {
        Optional<Producto> producto = productoService.findById(id);

        if (producto.isPresent()) {
            model.addAttribute("producto", producto.get());
            return "form-producto"; // Reutilizamos el mismo formulario que el de "nuevo"
        } else {
            redirectAttrs.addFlashAttribute("error", "El producto no existe");
            return "redirect:/productos";
        }
    }

    // 2. MÉTODO PARA GUARDAR (Sirve para Crear y para Editar)
    @PostMapping("/guardar")
    public String guardarProducto(@ModelAttribute Producto producto, RedirectAttributes redirectAttrs) {
        // Spring Data JPA detecta automáticamente:
        // - Si el producto NO tiene ID -> Hace un INSERT (Crear)
        // - Si el producto TIENE ID -> Hace un UPDATE (Editar)
        productoService.save(producto);
        redirectAttrs.addFlashAttribute("mensaje", "Producto guardado con éxito");
        return "redirect:/productos";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarWeb(@PathVariable Long id){
        if(productoService.findById(id).isPresent()) {
            productoService.deleteById(id);
        }
        return "redirect:/productos";
    }


    @GetMapping("/json")
    @ResponseBody
    public List<Producto> getAll(){
        return productoService.findAll();
    }

    @PostMapping("/api")
    @ResponseBody
    public Producto create(@RequestBody Producto producto){
        return productoService.save(producto);
    }
}