package biblioteca.modelo.dominio;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/*
  Préstamo:
  - Guarda Libro y Usuario como copias para evitar aliasing.
  - Calcula fecha límite automáticamente (15 días).
  - Getter de Libro/Usuario devuelve nuevas copias.
*/
public class Prestamo {

    private Libro libro;
    private Usuario usuario;
    private LocalDate finicio;
    private LocalDate fLimite;
    private boolean devuelto;
    private LocalDate fDevolucion;

    public Prestamo(Libro libro, Usuario usuario, LocalDate finicio) {
        // Crea un préstamo guardando copias de libro y usuario.
        // Calcula automáticamente la fecha límite sumando 15 días.
        // Inicializa a null la fecha de devolución
        setLibro(libro);
        setUsuario(usuario);
        setFinicio(finicio);
        this.fLimite = finicio.plusDays(15);
        this.devuelto = false;
        this.fDevolucion = null;
    }

    public Libro getLibro() {
        // Devuelve una copia del libro asociado.
        return new Libro(libro);
    }

    public void setLibro(Libro libro) {
        if (libro == null)
        {
            throw new IllegalArgumentException("Libro nulo.");
        }
        this.libro = new Libro(libro);
    }
    public void setUsuario(Usuario usuario) {
        if (usuario == null)
        {
            throw new IllegalArgumentException("Usuario nulo.");
        }
        this.usuario = new Usuario(usuario);
    }

    public Usuario getUsuario() {
        // Devuelve una copia del usuario asociado.
        return new Usuario(usuario);
    }

    public LocalDate getFinicio() {
        // Devuelve la fecha de inicio del préstamo.
        return finicio;
    }

    public void setFinicio(LocalDate finicio) {
        if (finicio == null) {
            throw new IllegalArgumentException("Fecha nula.");
        }
        this.finicio = finicio;
    }

    public LocalDate getfLimite() {
        // Devuelve la fecha límite del préstamo.
        return fLimite;
    }

    public boolean isDevuelto() {
        // Indica si el préstamo esta devuelto.
        return devuelto;
    }

    public LocalDate getfDevolucion() {
        // Devuelve la fecha de devolución (puede ser null).
        return fDevolucion;
    }

    public int diasRetraso() {
        // Calcula los días de retraso respecto a la fecha límite.
        LocalDate referencia;

        if (devuelto) {
            referencia = fDevolucion;
        } else {
            referencia = LocalDate.now();
        }

        if (!referencia.isAfter(fLimite)) {
            return 0;
        }

        return (int) ChronoUnit.DAYS.between(fLimite, referencia);
    }

    public boolean estaVencido() {
        // Indica si está vencido (pasada la fecha límite y no devuelto).
        return !devuelto && LocalDate.now().isAfter(fLimite);
    }

    public void marcarDevuelto(LocalDate fecha) {
        // Marca el préstamo como devuelto y guarda la fecha.
        if (fecha == null) {
            throw new IllegalArgumentException("Fecha devolución nula.");
        }
        devuelto = true;
        fDevolucion = fecha;
    }

    @Override
    public String toString() {
        // Devuelve una representación legible del préstamo.
        return "Préstamo{libro=" + libro + ", usuario=" + usuario +
                ", FechaInicio=" + finicio + ", FechaLímite=" + fLimite +
                ", ¿Devuelto?=" + devuelto + ", FechaDevolución=" + fDevolucion +
                ", DíasDeRetraso=" + diasRetraso() + "}";
    }
}
