package biblioteca.modelo.negocio;

import biblioteca.modelo.dominio.Libro;
import biblioteca.modelo.dominio.Prestamo;
import biblioteca.modelo.dominio.Usuario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/*
  Préstamos:
  Colección de préstamos implementada con un ArrayList.
  - prestar: registra un préstamo y devuelve una copia del préstamo creado.
    No permite prestar el mismo libro al mismo usuario si ya hay un préstamo activo sin devolver.
  - devolver: marca como devuelto el préstamo activo que coincida.
  - todos(usuario) y todos(): devuelven copias para evitar aliasing.
*/
public class Prestamos {

    private List<Prestamo> prestamos;

    public Prestamos() {
        // Inicializa el ArrayList interno de préstamos.
        prestamos = new ArrayList<>();
    }

    public Prestamo prestar(Libro libro, Usuario usuario, LocalDate fecha) {
        // Registra un préstamo nuevo.
        // No permite duplicados (mismo libro y usuario sin devolver).
        // Devuelve una copia del prestamo creado.
        if (libro == null) {
            throw new IllegalArgumentException("Libro nulo.");
        }
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario nulo.");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("Fecha nula.");
        }

        // Comprobamos si ya existe un préstamo activo del mismo libro para el mismo usuario
        for (Prestamo p : prestamos) {
            boolean mismoLibro = p.getLibro().equals(libro);
            boolean mismoUsuario = p.getUsuario().equals(usuario);
            boolean activo = !p.isDevuelto();
            if (mismoLibro && mismoUsuario && activo) {
                throw new IllegalStateException("El usuario ya tiene este libro prestado y no lo ha devuelto.");
            }
        }

        Prestamo nuevoPrestamo = new Prestamo(libro, usuario, fecha);
        prestamos.add(nuevoPrestamo);

        // Devolvemos una copia
        Prestamo copia = new Prestamo(nuevoPrestamo.getLibro(), nuevoPrestamo.getUsuario(), nuevoPrestamo.getFinicio());
        if (nuevoPrestamo.isDevuelto()) {
            copia.marcarDevuelto(nuevoPrestamo.getfDevolucion());
        }
        return copia;
    }

    public boolean devolver(Libro libro, Usuario usuario, LocalDate fecha) {
        // Busca el préstamo activo que coincida y lo marca como devuelto.
        if (libro == null) {
            throw new IllegalArgumentException("Libro nulo.");
        }
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario nulo.");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("Fecha nula.");
        }

        for (Prestamo p : prestamos) {
            boolean mismoLibro = p.getLibro().equals(libro);
            boolean mismoUsuario = p.getUsuario().equals(usuario);
            boolean activo = !p.isDevuelto();

            if (mismoLibro && mismoUsuario && activo) {
                p.marcarDevuelto(fecha);
                return true;
            }
        }

        return false;
    }

    public List<Prestamo> todos(Usuario usuario) {
        // Devuelve todos los préstamos de un usuario (activos e históricos) como copias.
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario nulo.");
        }

        List<Prestamo> resultado = new ArrayList<>();

        for (Prestamo p : prestamos) {
            if (p.getUsuario().equals(usuario)) {
                Prestamo copia = new Prestamo(p.getLibro(), p.getUsuario(), p.getFinicio());
                if (p.isDevuelto()) {
                    copia.marcarDevuelto(p.getfDevolucion());
                }
                resultado.add(copia);
            }
        }

        return resultado;
    }

    public List<Prestamo> todos() {
        // Devuelve todos los préstamos registrados como copias.
        List<Prestamo> resultado = new ArrayList<>();

        for (Prestamo p : prestamos) {
            Prestamo copia = new Prestamo(p.getLibro(), p.getUsuario(), p.getFinicio());
            if (p.isDevuelto()) {
                copia.marcarDevuelto(p.getfDevolucion());
            }
            resultado.add(copia);
        }

        return resultado;
    }
}
