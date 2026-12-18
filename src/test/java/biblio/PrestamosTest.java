package biblio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PrestamosTest {

    @Mock
    private Catalogo catalogo;

    @Mock
    private Avisos avisos;

    @InjectMocks
    private Prestamos prestamos;

    @Test
    void prestarLibroCuandoEstaDisponibleDevuelveTrueYEnviaAviso() {
        when(catalogo.estaDisponible("1984")).thenReturn(true);

        boolean resultado = prestamos.prestarLibro("1984", "ana@ejemplo.com");

        assertTrue(resultado);
        verify(catalogo).marcarPrestado("1984");
        verify(avisos).enviar("ana@ejemplo.com", "Has cogido el libro: 1984");
    }

    @Test
    void prestarLibroCuandoNoEstaDisponibleDevuelveFalseYNoPresta() {
        when(catalogo.estaDisponible("1984")).thenReturn(false);

        boolean resultado = prestamos.prestarLibro("1984", "ana@ejemplo.com");

        assertFalse(resultado);
        verify(catalogo, never()).marcarPrestado(anyString());
        verify(avisos, never()).enviar(anyString(), anyString());
    }
}