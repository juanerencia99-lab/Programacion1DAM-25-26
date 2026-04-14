package biblioteca.modelo.dominio;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/*
  Libro:
  - ISBN es el identificador único (equals/hashCode por ISBN).
  - Un libro puede tener cualquier número de autores (sin límite).
  - En el constructor se usan setters para validar.
  - El constructor copia crea una copia profunda de los autores.
*/
public class Libro implements Comparable<Libro> {

    public static final String ISBN_PATTERN = "\\d{3}-\\d{2}-\\d{5}-\\d{2}-\\d";

    private String isbn;
    private String titulo;
    private int anio;

    private Categoria categoria;
    private List<Autor> autores;

    public Libro(String isbn, String titulo, int anio, Categoria categoria) {
        // Crea un libro, inicializa el ArrayList de autores y valida con setters.
        autores = new ArrayList<>();

        setIsbn(isbn);
        setTitulo(titulo);
        setAnio(anio);
        setCategoria(categoria);
    }

    public Libro(Libro libro) {
        // Constructor copia: copia profunda del libro y de su lista de autores.
        if (libro == null) {
            throw new IllegalArgumentException("El libro no puede ser nulo.");
        }

        autores = new ArrayList<>();

        setIsbn(libro.getIsbn());
        setTitulo(libro.getTitulo());
        setAnio(libro.getAnio());
        setCategoria(libro.getCategoria());

        for (Autor autor : libro.autores) {
            addAutor(autor);
        }
    }

    public String getIsbn() {
        // Devuelve el ISBN.
        return isbn;
    }

    public void setIsbn(String isbn) {
        // Asigna el ISBN validándolo con ISBN_PATTERN.
        if (isbn == null) {
            throw new IllegalArgumentException("El ISBN no puede ser nulo.");
        }
        if (!isbn.matches(ISBN_PATTERN)) {
            throw new IllegalArgumentException("ISBN inválido. El formato debe ser 123-45-67890-12-1");
        }
        this.isbn = isbn;
    }

    public String getTitulo() {
        // Devuelve el título.
        return titulo;
    }

    public void setTitulo(String titulo) {
        // Asigna el titulo (no puede ser null).
        if (titulo == null) {
            throw new IllegalArgumentException("El título no puede ser nulo.");
        }
        this.titulo = titulo;
    }

    public int getAnio() {
        // Devuelve el año de publicación.
        return anio;
    }

    public void setAnio(int anio) {
        // Asigna el año (no puede ser negativo o del futuro).
        if ((anio < 0) || (anio > 2026)) {
            throw new IllegalArgumentException("El año es inválido.");
        }
        this.anio = anio;
    }

    public Categoria getCategoria() {
        // Devuelve la categoria.
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        // Asigna la categoria. Si es null, se usa OTROS.
        if (categoria == null) {
            categoria = Categoria.OTROS;
        }
        this.categoria = categoria;
    }

    public void addAutor(Autor a) {
        // Añade un autor (copia) a la lista.
        if (a == null) {
            throw new IllegalArgumentException("El autor no puede ser nulo.");
        }

        autores.add(new Autor(a));
    }

    private String autoresComoCadena() {
        // Construye una cadena con los autores.
        String cadena = "";

        for (int i = 0; i < autores.size(); i++) {
            cadena += autores.get(i).getNombreCompleto();
            if (i < autores.size() - 1) {
                cadena += ", ";
            }
        }

        if (cadena.isEmpty()) {
            cadena = "(sin autores)";
        }

        return cadena;
    }


    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Libro)) {
            return false;
        }
        Libro libro = (Libro)o;//// Casteo del objeto o que vino por parámetro para que sea un objeto de tipo libro.

        return Objects.equals(getIsbn(), libro.getIsbn());
    }

    @Override
    public int hashCode() {
        return isbn.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        // Devuelve una representación legible del libro.
        return "{ISBN='" + isbn + "', Título='" + titulo + "', Año=" + anio +
                ", NºAutores=" + autores.size() + ", Categoría=" + categoria +
                ", Autores=" + autoresComoCadena() + "}";
    }

    //Compara un libro con otro por título ignorando caps (IgnoreCase).
    @Override
    public int compareTo(Libro o) {
        int compare = this.titulo.compareToIgnoreCase(o.titulo);
        if (compare != 0) return compare;
        // Desempatamos por ISBN si el título es igual (coherente con equals)
        return this.isbn.compareToIgnoreCase(o.isbn);
    }
}
