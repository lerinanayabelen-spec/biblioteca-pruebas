package biblio;

public class Prestamos {

    private final Catalogo catalogo;
    private final Avisos avisos;

    public Prestamos(Catalogo catalogo, Avisos avisos) {
        this.catalogo = catalogo;
        this.avisos = avisos;
    }

    public boolean prestarLibro(String titulo, String correo) {
        if (!catalogo.estaDisponible(titulo)) {
            return false;
        }
        catalogo.marcarPrestado(titulo);
        avisos.enviar(correo, "Has cogido el libro: " + titulo);
        return true;
    }
}
