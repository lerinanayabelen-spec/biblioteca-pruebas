package biblio;

// Lo que Prestamos necesita de la base de datos de libros
public interface Catalogo {
    boolean estaDisponible(String titulo);
    void marcarPrestado(String titulo);
}
