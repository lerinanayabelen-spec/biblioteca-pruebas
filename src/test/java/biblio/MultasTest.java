package biblio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class MultasTest {

    @Test
    void sinRetrasoNoHayMulta() {
        assertEquals(0, Multas.multa(0));
    }

    @ParameterizedTest
    @CsvSource({
            "0, 0",
            "1, 2",
            "7, 2",
            "8, 5",
            "30, 5",
            "31, 10"
    })
    void multaSegunDias(int dias, int esperada) {
        assertEquals(esperada, Multas.multa(dias));
    }

    @Test
    void diasNegativosLanzanError() {
        assertThrows(IllegalArgumentException.class, () -> Multas.multa(-1));
    }
}

