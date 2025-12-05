package com.sergi.mi_crm.controller;

import com.sergi.mi_crm.model.Usuario;
import com.sergi.mi_crm.service.UsuarioService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController( UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    //Read (READ)
    @GetMapping
    public List<Usuario> getAll(){
        return usuarioService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Usuario> getUsuarioById(@PathVariable Long id){
        return usuarioService.findById(id);
    }

    //Create (CREATE)
    @PostMapping
    public Usuario create(@RequestBody Usuario usuario){
        return usuarioService.save(usuario);
    }

    //Update (UPDATE)
    @PutMapping("/{id}")
    public Usuario update(@PathVariable Long id, @RequestBody Usuario datosNuevos){
        Usuario existente = usuarioService.findById(id)
                .orElseThrow(() ->  new RuntimeException("Usuario no encontrado!"));

        //Actualizamos datos
        existente.setNombre(datosNuevos.getNombre());
        existente.setTelefono(datosNuevos.getTelefono());
        existente.setEmail(datosNuevos.getEmail());

        return usuarioService.save(existente);
    }
    //Delete (DELETE)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        usuarioService.deleteById(id);
    }
}
