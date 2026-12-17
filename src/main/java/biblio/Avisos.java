package biblio;

// Lo que Prestamos necesita para avisar por correo
public interface Avisos {
    void enviar(String correo, String texto);
}
