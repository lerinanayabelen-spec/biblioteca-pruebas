package biblio;

public class Main {
    public static void main(String[] args) {
        // Probar "a mano"
        System.out.println("Multa con 0 días -> " + Multas.multa(0) + " €");
        System.out.println("Multa con 5 días -> " + Multas.multa(5) + " €");
        System.out.println("Multa con 40 días -> " + Multas.multa(40) + " €");

        ListaPrestamos lista = new ListaPrestamos();
        lista.prestar("El Quijote");
        lista.prestar("Matilda");
        System.out.println("Libros prestados -> " + lista.numeroLibros());

        // ¿Y Prestamos? Necesita un catálogo y un servicio de avisos
        // que todavía no existen...
    }
}
