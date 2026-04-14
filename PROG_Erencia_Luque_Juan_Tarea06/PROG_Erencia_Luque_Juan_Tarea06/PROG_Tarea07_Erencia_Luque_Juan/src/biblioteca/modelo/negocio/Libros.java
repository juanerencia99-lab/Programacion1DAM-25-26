package biblioteca.modelo.negocio;

import biblioteca.modelo.dominio.Audiolibro;
import biblioteca.modelo.dominio.Libro;

import java.util.ArrayList;
import java.util.List;

/*
  Libros:
  Colección de libros implementada con un ArrayList.
  - alta: inserta si no existe el ISBN (lanza excepción si falla).
  - baja: elimina por ISBN.
  - buscar: devuelve una copia del libro encontrado.
  - todos: devuelve una lista con copias (copia profunda).
*/
public class Libros {

    private List<Libro> libros;

    public Libros() {
        // Inicializa el ArrayList interno.
        libros = new ArrayList<>();
    }

    public void alta(Libro libro) {
        // Inserta una copia del libro si no existe otro con el mismo ISBN.
        // Si falla, lanza una excepción.
        if (libro == null) {
            throw new IllegalArgumentException("Libro nulo.");
        }

        // Llama a buscar(libro):
        // Si devuelve algo distinto de null, significa que ya está en la lista
        if (buscar(libro) != null) {
            throw new IllegalArgumentException("Ya existe un libro con ese ISBN.");
        }

        // Inserta una copia del libro o del audiolibro en función de lo que sea
        if (libro instanceof Audiolibro) {
            libros.add(new Audiolibro((Audiolibro) libro));
        } else {
        libros.add(new Libro(libro));
        }
    }
    public boolean baja(Libro libro) {
        // Elimina el libro por ISBN.
        if (libro == null) {
            throw new IllegalArgumentException("Libro nulo.");
        }

        // remove(Object) usa equals() internamente y devuelve true si lo encontró y eliminó
        return libros.remove(libro);
    }

    public Libro buscar(Libro libro) {
        // Busca un libro por ISBN y devuelve una copia (evita aliasing).
        if (libro == null) {
            throw new IllegalArgumentException("Libro nulo.");
        }

        // indexOf() usa equals() internamente para localizar el elemento
        int indice = libros.indexOf(libro);
       if (indice > -1) {
           Libro libroEncontrado = libros.get(indice);
           if (libroEncontrado instanceof Audiolibro) {    //Si es un audiolibro devuelve una copia parseada
               return new Audiolibro((Audiolibro) libroEncontrado);
           } else {
                   return new Libro(libroEncontrado);     //Si es un libro devuelve una copia del libro
               }
       }

        // Si no encuentra nada devuelve null
        return null;
    }

    public List<Libro> todos() {
        // Devuelve todos los libros en una lista con copias profundas en función del tipo de libro que sean.
        List<Libro> resultado = new ArrayList<>();

        for (Libro l : libros) {
            if (l instanceof Audiolibro) {
                resultado.add(new Audiolibro((Audiolibro) l));
            } else {
                resultado.add(new Libro(l));
            }
        }
            return resultado;
    }
}
