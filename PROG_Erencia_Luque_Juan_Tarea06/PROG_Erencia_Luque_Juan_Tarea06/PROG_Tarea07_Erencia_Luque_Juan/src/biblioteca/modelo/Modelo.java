package biblioteca.modelo;

import biblioteca.modelo.dominio.Libro;
import biblioteca.modelo.dominio.Prestamo;
import biblioteca.modelo.dominio.Usuario;
import biblioteca.modelo.negocio.Libros;
import biblioteca.modelo.negocio.Prestamos;
import biblioteca.modelo.negocio.Usuarios;

import java.time.LocalDate;
import java.util.List;

/*
  Modelo:
  Mantiene las colecciones (Libros, Usuarios, Préstamos).
  Se apoya en las clases de negocio para gestionar listas y copias (aliasing).
*/
public class Modelo {

    private Libros libros;
    private Usuarios usuarios;
    private Prestamos prestamos;

    public Modelo() {
        // Constructor por defecto. La inicialización real se hace en comenzar().
    }

    public void comenzar() {
        // Crea las colecciones de negocio (ArrayList).
        libros = new Libros();
        usuarios = new Usuarios();
        prestamos = new Prestamos();
    }

    public void terminar() {
        // Muestra un mensaje informativo al finalizar el modelo.
        System.out.println("Termina Modelo...¡Hasta luego,Lucas!");
    }

    public void alta(Libro libro) {
        // Inserta un libro en la colección de libros (lanza excepción si falla).
        if (libros == null) {
            throw new IllegalStateException("Modelo no iniciado.");
        }
        libros.alta(libro);
    }

    public boolean baja(Libro libro) {
        // Elimina un libro de la colección.
        if (libros == null) {
            throw new IllegalStateException("Modelo no iniciado.");
        }
        return libros.baja(libro);
    }

    public Libro buscar(Libro libro) {
        // Busca un libro y devuelve una copia si existe.
        if (libros == null) {
            throw new IllegalStateException("Modelo no iniciado.");
        }
        return libros.buscar(libro);
    }

    public List<Libro> listadoLibros() {
        // Devuelve una lista de libros con copias profundas.
        if (libros == null) {
            throw new IllegalStateException("Modelo no iniciado.");
        }
        return libros.todos();
    }

    public void alta(Usuario usuario) {
        // Inserta un usuario en la colección de usuarios.
        if (usuarios == null) {
            throw new IllegalStateException("Modelo no iniciado.");
        }
        usuarios.alta(usuario);
    }

    public boolean baja(Usuario usuario) {
        // Elimina un usuario de la colección de usuarios.
        if (usuarios == null) {
            throw new IllegalStateException("Modelo no iniciado.");
        }
        return usuarios.baja(usuario);
    }

    public Usuario buscar(Usuario usuario) {
        // Busca un usuario y devuelve una copia si existe.
        if (usuarios == null) {
            throw new IllegalStateException("Modelo no iniciado.");
        }
        return usuarios.buscar(usuario);
    }

    public List<Usuario> listadoUsuarios() {
        // Devuelve una lista de usuarios con copias profundas.
        if (usuarios == null) {
            throw new IllegalStateException("Modelo no iniciado.");
        }
        return usuarios.todos();
    }

    public void prestar(Libro libro, Usuario usuario, LocalDate fecha) {
        // Registra un préstamo si existen libro y usuario y no hay préstamo duplicado activo.
        if (prestamos == null || libros == null || usuarios == null) {
            throw new IllegalStateException("Modelo no iniciado.");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("Fecha nula.");
        }

        Libro l = libros.buscar(libro);
        if (l == null) {
            throw new IllegalArgumentException("El libro no existe.");
        }

        Usuario u = usuarios.buscar(usuario);
        if (u == null) {
            throw new IllegalArgumentException("El usuario no existe.");
        }

        prestamos.prestar(l, u, fecha);
    }

    public boolean devolver(Libro libro, Usuario usuario, LocalDate fecha) {
        // Marca como devuelto el préstamo activo que coincida.
        if (prestamos == null || libros == null || usuarios == null) {
            throw new IllegalStateException("Modelo no iniciado.");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("Fecha nula.");
        }
        return prestamos.devolver(libro, usuario, fecha);
    }

    public List<Prestamo> listadoPrestamos(Usuario usuario) {
        // Devuelve el histórico de prestamos de un usuario.
        if (prestamos == null) {
            throw new IllegalStateException("Modelo no iniciado.");
        }
        return prestamos.todos(usuario);
    }

    public List<Prestamo> listadoPrestamos() {
        // Devuelve el histórico completo de préstamos.
        if (prestamos == null) {
            throw new IllegalStateException("Modelo no iniciado.");
        }
        return prestamos.todos();
    }
}
