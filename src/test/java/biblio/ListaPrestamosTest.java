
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
    void prestarLibroDisponibleMarcaPrestadoEnviaAvisoYDevuelveTrue() {
        String titulo = "El Quijote";
        String correo = "alumno@ejemplo.com";
        when(catalogo.estaDisponible(titulo)).thenReturn(true);

        boolean resultado = prestamos.prestarLibro(titulo, correo);

        assertTrue(resultado);
        verify(catalogo).estaDisponible(titulo);
        verify(catalogo).marcarPrestado(titulo);
        verify(avisos).enviar(correo, "Has cogido el libro: " + titulo);
        verifyNoMoreInteractions(catalogo, avisos);
    }

    @Test
    void prestarLibroNoDisponibleNoMarcaPrestadoNiEnviaAvisoYDevuelveFalse() {
        String titulo = "El Quijote";
        String correo = "alumno@ejemplo.com";
        when(catalogo.estaDisponible(titulo)).thenReturn(false);

        boolean resultado = prestamos.prestarLibro(titulo, correo);

        assertFalse(resultado);
        verify(catalogo).estaDisponible(titulo);
        verify(catalogo, never()).marcarPrestado(anyString());
        verifyNoInteractions(avisos);
    }
}