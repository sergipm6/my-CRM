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
        Cliente c = new Cliente();
        c.setNombre("Juan Pérez");
        c.setEmail("juanperez@email.com");
        c.setTelefono("600123456");

        Usuario u = new Usuario();
        u.setNombre("Sergi Parreño");
        u.setEmail("sergi@gmail.com");
        u.setTelefono(644958563);

        Producto pr = new Producto();
        pr.setNombre("Lenovo");
        pr.setDescripcion("500gb SSD, 16gb RAM, IntelCore i5, RTX 4060");
        pr.setPrecio(700.00);
        pr.setStock(9);

        Pedido p = new Pedido();
        p.setDescripcion("Portátil amarillo");
        p.setTotal(899.99);
        p.setFecha(LocalDate.of(2000, 6, 20));
        p.setCliente(c);
        p.setUsuario(u); // ✅ Asignar el usuario al pedido

        // Guardar en orden lógico
        clienteRepository.save(c);
        usuarioRepository.save(u);
        pedidoRepository.save(p);

        System.out.println("✅ Cliente guardado correctamente en la base de datos!");
        System.out.println("Pedido: " + p.getDescripcion() + " guardado correctamente.");
        System.out.println("Por un total de: " + p.getTotal() + " euros.");
        System.out.println("✅ Usuario con nombre: " + u.getNombre() + " y email: " + u.getEmail() + " ha sido introducido correctamente en la base de datos.");
    }
}
