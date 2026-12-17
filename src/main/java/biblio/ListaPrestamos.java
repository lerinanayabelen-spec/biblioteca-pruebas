package biblio;

import java.util.ArrayList;
import java.util.List;

// Los libros que tiene prestados un alumno (como mucho, 3)
public class ListaPrestamos {

    public static final int MAXIMO = 3;
    private final List<String> libros = new ArrayList<>();

    public boolean prestar(String titulo) {
        if (!puedePrestar()) {
            return false;
        }
        libros.add(titulo);
        return true;
    }

    public void devolver(String titulo) {
        libros.remove(titulo);
    }

    public int numeroLibros() {
        return libros.size();
    }

    public boolean puedePrestar() {
        return libros.size() < MAXIMO;
    }
}
