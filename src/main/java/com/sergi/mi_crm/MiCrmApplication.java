package com.sergi.mi_crm;

import com.sergi.mi_crm.model.Pedido;
import com.sergi.mi_crm.model.Producto;
import com.sergi.mi_crm.model.Usuario;
import com.sergi.mi_crm.repository.PedidoRepository;
import com.sergi.mi_crm.repository.ProductoRepository;
import com.sergi.mi_crm.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.sergi.mi_crm.repository.ClienteRepository;
import com.sergi.mi_crm.model.Cliente;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootApplication
public class MiCrmApplication implements CommandLineRunner {

    @Autowired
    private ClienteRepository clienteRepository;
    @Autowired
    private PedidoRepository pedidoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private ProductoRepository productoRepository;

    public static void main(String[] args) {
        SpringApplication.run(MiCrmApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

    }
}
