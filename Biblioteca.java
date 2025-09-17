import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Libro> libros;
    private List<Usuario> usuarios;

    public Biblioteca() {
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    public void registrarLibro(Libro libro) {
        libros.add(libro);
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void prestarLibro(String isbn, String idUsuario) {
        Libro libro = buscarLibroPorISBN(isbn);
        Usuario usuario = buscarUsuarioPorID(idUsuario);

        if (libro != null && usuario != null) {
            libro.prestar();
            // Aquí se podría añadir la lógica para asociar el libro prestado al usuario
        } else {
            System.out.println("No se pudo prestar el libro. Verifique el ISBN y el ID de usuario.");
        }
    }

    public void devolverLibro(String isbn) {
        Libro libro = buscarLibroPorISBN(isbn);

        if (libro != null) {
            libro.devolver();
            // Aquí se podría añadir la lógica para desasociar el libro del usuario
        } else {
            System.out.println("No se encontró el libro con ISBN: " + isbn);
        }
    }

    private Libro buscarLibroPorISBN(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }

    private Usuario buscarUsuarioPorID(String idUsuario) {
        for (Usuario usuario : usuarios) {
            if (usuario.getIdUsuario().equals(idUsuario)) {
                return usuario;
            }
        }
        return null;
    }
}
