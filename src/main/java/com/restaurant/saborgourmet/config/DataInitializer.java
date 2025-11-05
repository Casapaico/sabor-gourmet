package com.restaurant.saborgourmet.config;

import com.restaurant.saborgourmet.model.*;
import com.restaurant.saborgourmet.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private MesaRepository mesaRepository;

    @Autowired
    private PlatoRepository platoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Override
    public void run(String... args) throws Exception {
        // Crear usuarios si no existen
        if (usuarioRepository.count() == 0) {
            crearUsuarios();
            System.out.println("✓ Usuarios creados exitosamente");
        }

        // Crear mesas si no existen
        if (mesaRepository.count() == 0) {
            crearMesas();
            System.out.println("✓ Mesas creadas exitosamente");
        }

        // Crear platos si no existen
        if (platoRepository.count() == 0) {
            crearPlatos();
            System.out.println("✓ Platos creados exitosamente");
        }

        // Crear clientes de prueba si no existen
        if (clienteRepository.count() == 0) {
            crearClientes();
            System.out.println("✓ Clientes de prueba creados exitosamente");
        }

        System.out.println("\n========================================");
        System.out.println("  SISTEMA INICIALIZADO CORRECTAMENTE");
        System.out.println("========================================");
        System.out.println("Usuarios disponibles:");
        System.out.println("  admin    / 123456 (ADMIN)");
        System.out.println("  mozo     / 123456 (MOZO)");
        System.out.println("  cocinero / 123456 (COCINERO)");
        System.out.println("  cajero   / 123456 (CAJERO)");
        System.out.println("========================================\n");
    }

    private void crearUsuarios() {
        // Usuario ADMIN
        Usuario admin = new Usuario();
        admin.setNombreUsuario("admin");
        admin.setContrasena(passwordEncoder.encode("123456"));
        admin.setRol(Usuario.Rol.ADMIN);
        admin.setEstado(true);
        usuarioRepository.save(admin);

        // Usuario MOZO
        Usuario mozo = new Usuario();
        mozo.setNombreUsuario("mozo");
        mozo.setContrasena(passwordEncoder.encode("123456"));
        mozo.setRol(Usuario.Rol.MOZO);
        mozo.setEstado(true);
        usuarioRepository.save(mozo);

        // Usuario COCINERO
        Usuario cocinero = new Usuario();
        cocinero.setNombreUsuario("cocinero");
        cocinero.setContrasena(passwordEncoder.encode("123456"));
        cocinero.setRol(Usuario.Rol.COCINERO);
        cocinero.setEstado(true);
        usuarioRepository.save(cocinero);

        // Usuario CAJERO
        Usuario cajero = new Usuario();
        cajero.setNombreUsuario("cajero");
        cajero.setContrasena(passwordEncoder.encode("123456"));
        cajero.setRol(Usuario.Rol.CAJERO);
        cajero.setEstado(true);
        usuarioRepository.save(cajero);
    }

    private void crearMesas() {
        for (int i = 1; i <= 10; i++) {
            Mesa mesa = new Mesa();
            mesa.setNumero(i);
            mesa.setCapacidad(i <= 5 ? 4 : 6);
            mesa.setEstado(Mesa.EstadoMesa.DISPONIBLE);
            mesaRepository.save(mesa);
        }
    }

    private void crearPlatos() {
        // ENTRADAS
        Plato entrada1 = new Plato();
        entrada1.setNombre("Ceviche de Pescado");
        entrada1.setTipo(Plato.TipoPlato.ENTRADA);
        entrada1.setPrecio(new BigDecimal("25.00"));
        entrada1.setDescripcion("Fresco ceviche de pescado con limón y ají");
        entrada1.setEstado(true);
        platoRepository.save(entrada1);

        Plato entrada2 = new Plato();
        entrada2.setNombre("Tequeños");
        entrada2.setTipo(Plato.TipoPlato.ENTRADA);
        entrada2.setPrecio(new BigDecimal("15.00"));
        entrada2.setDescripcion("Tequeños crujientes con queso");
        entrada2.setEstado(true);
        platoRepository.save(entrada2);

        // FONDOS
        Plato fondo1 = new Plato();
        fondo1.setNombre("Lomo Saltado");
        fondo1.setTipo(Plato.TipoPlato.FONDO);
        fondo1.setPrecio(new BigDecimal("35.00"));
        fondo1.setDescripcion("Tradicional lomo saltado con papas fritas");
        fondo1.setEstado(true);
        platoRepository.save(fondo1);

        Plato fondo2 = new Plato();
        fondo2.setNombre("Arroz con Mariscos");
        fondo2.setTipo(Plato.TipoPlato.FONDO);
        fondo2.setPrecio(new BigDecimal("40.00"));
        fondo2.setDescripcion("Arroz con mariscos frescos del día");
        fondo2.setEstado(true);
        platoRepository.save(fondo2);

        // POSTRES
        Plato postre1 = new Plato();
        postre1.setNombre("Tres Leches");
        postre1.setTipo(Plato.TipoPlato.POSTRE);
        postre1.setPrecio(new BigDecimal("12.00"));
        postre1.setDescripcion("Delicioso pastel tres leches");
        postre1.setEstado(true);
        platoRepository.save(postre1);

        Plato postre2 = new Plato();
        postre2.setNombre("Suspiro Limeño");
        postre2.setTipo(Plato.TipoPlato.POSTRE);
        postre2.setPrecio(new BigDecimal("10.00"));
        postre2.setDescripcion("Suspiro limeño tradicional");
        postre2.setEstado(true);
        platoRepository.save(postre2);

        // BEBIDAS
        Plato bebida1 = new Plato();
        bebida1.setNombre("Chicha Morada");
        bebida1.setTipo(Plato.TipoPlato.BEBIDA);
        bebida1.setPrecio(new BigDecimal("8.00"));
        bebida1.setDescripcion("Refrescante chicha morada");
        bebida1.setEstado(true);
        platoRepository.save(bebida1);

        Plato bebida2 = new Plato();
        bebida2.setNombre("Pisco Sour");
        bebida2.setTipo(Plato.TipoPlato.BEBIDA);
        bebida2.setPrecio(new BigDecimal("18.00"));
        bebida2.setDescripcion("Clásico pisco sour peruano");
        bebida2.setEstado(true);
        platoRepository.save(bebida2);
    }

    private void crearClientes() {
        Cliente cliente1 = new Cliente();
        cliente1.setDni("12345678");
        cliente1.setNombres("Juan Carlos");
        cliente1.setApellidos("Pérez García");
        cliente1.setTelefono("987654321");
        cliente1.setCorreo("juan.perez@email.com");
        cliente1.setEstado(true);
        clienteRepository.save(cliente1);

        Cliente cliente2 = new Cliente();
        cliente2.setDni("87654321");
        cliente2.setNombres("María Elena");
        cliente2.setApellidos("López Ramírez");
        cliente2.setTelefono("987123456");
        cliente2.setCorreo("maria.lopez@email.com");
        cliente2.setEstado(true);
        clienteRepository.save(cliente2);

        Cliente cliente3 = new Cliente();
        cliente3.setDni("45678912");
        cliente3.setNombres("Pedro Antonio");
        cliente3.setApellidos("Sánchez Torres");
        cliente3.setTelefono("998765432");
        cliente3.setCorreo("pedro.sanchez@email.com");
        cliente3.setEstado(true);
        clienteRepository.save(cliente3);
    }
}
