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

    // --- VISTAS WEB (Devuelven HTML) ---

    @GetMapping
    public String listarProductosWeb(Model model) {
        model.addAttribute("productos", productoService.findAll());
        return "lista-productos"; // Renderiza el HTML con Bootstrap
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("producto", new Producto());
        return "form-producto"; // Crearemos este HTML después
    }

    // --- ENDPOINTS API (Devuelven JSON para JS) ---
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


    @GetMapping("/eliminar/{id}")
    public String eliminarWeb(@PathVariable Long id){
        if(productoService.findById(id).isPresent()) {
            productoService.deleteById(id);
        }
        return "redirect:/productos";

    }

    @PostMapping("/guardar")
    public String guardarProducto(@ModelAttribute Producto producto, RedirectAttributes redirectAttrs) {
        productoService.save(producto);
        redirectAttrs.addFlashAttribute( "mensaje", "Producto guardado con éxito");
        return "redirect:/productos";
    }
}