package biblio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ListaPrestamosTest {

    private ListaPrestamos lista;

    @BeforeEach
    void setUp() {
        lista = new ListaPrestamos();
    }

    @Test
    void listaNuevaEstaVaciaYPuedePrestar() {
        assertEquals(0, lista.numeroLibros());
        assertTrue(lista.puedePrestar());
    }

    @Test
    void permitePrestarHastaElMaximoYRechazaElCuarto() {
        assertTrue(lista.prestar("Libro 1"));
        assertTrue(lista.prestar("Libro 2"));
        assertTrue(lista.prestar("Libro 3"));

        assertEquals(3, lista.numeroLibros());
        assertFalse(lista.puedePrestar());
        assertFalse(lista.prestar("Libro 4"));
        assertEquals(3, lista.numeroLibros());
    }

    @Test
    void devolverReduceElNumeroYPermitePrestarDeNuevo() {
        lista.prestar("Libro 1");
        lista.prestar("Libro 2");
        lista.prestar("Libro 3");

        lista.devolver("Libro 2");

        assertEquals(2, lista.numeroLibros());
        assertTrue(lista.puedePrestar());
        assertTrue(lista.prestar("Libro 4"));
        assertEquals(3, lista.numeroLibros());
    }
}
