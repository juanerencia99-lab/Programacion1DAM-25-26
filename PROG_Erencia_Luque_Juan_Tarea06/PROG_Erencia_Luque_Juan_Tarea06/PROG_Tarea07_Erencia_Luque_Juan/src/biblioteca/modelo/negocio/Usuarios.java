package biblioteca.modelo.negocio;

import biblioteca.modelo.dominio.Usuario;

import java.util.ArrayList;
import java.util.List;

/*
  Usuarios:
  Colección de usuarios implementada con un ArrayList.
  - alta: inserta si no existe el DNI (lanza excepción si falla).
  - baja: elimina por DNI.
  - buscar: devuelve una copia del usuario encontrado.
  - todos: devuelve una lista con copias (copia profunda).
*/
public class Usuarios {

    private List<Usuario> usuarios;

    public Usuarios() {
        // Inicializa el ArrayList interno.
        usuarios = new ArrayList<>();
    }

    public void alta(Usuario usuario) {
        // Inserta una copia del usuario si no existe otro con el mismo DNI.
        // Si falla, lanza una excepción.
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario nulo.");
        }

        if (buscar(usuario) != null) {
            throw new IllegalArgumentException("Ya existe un usuario con ese DNI.");
        }

        usuarios.add(new Usuario(usuario));
    }

    public boolean baja(Usuario usuario) {
        // Elimina el usuario por DNI.
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario nulo.");
        }

        // remove(Object) usa equals() internamente y devuelve true si lo encontró y eliminó
        return usuarios.remove(usuario);
    }

    public Usuario buscar(Usuario usuario) {
        // Busca un usuario por DNI y devuelve una copia (evita aliasing).
        if (usuario == null) {
            throw new IllegalArgumentException("Usuario nulo.");
        }

        // indexOf() usa equals() internamente para localizar el elemento
        int indice = usuarios.indexOf(usuario);
        if (indice != -1) {
            return new Usuario(usuarios.get(indice));
        }

        return null;
    }

    public List<Usuario> todos() {
        // Devuelve todos los usuarios en una lista con copias profundas.
        List<Usuario> resultado = new ArrayList<>();
        
        for (Usuario u : usuarios) {
            resultado.add(new Usuario(u));
        }

        return resultado;
    }
}
