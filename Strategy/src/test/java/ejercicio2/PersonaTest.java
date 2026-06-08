package ejercicio2;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class PersonaTest {

    @Test
    public void testFechaNacimientoFormatoCorto() {
        LocalDate fecha = LocalDate.of(1986, 6, 3);
        Persona p = new Persona("Angus", fecha);

        p.formato(new FormatoCorto());

        assertEquals("3-06-1986", p.fechaNacimiento());
    }

    @Test
    public void testFechaNacimientoFormatoLargo() {
        LocalDate fecha = LocalDate.of(1986, 6, 3);
        Persona p = new Persona("Ozzy", fecha);

        p.formato(new FormatoLargo());

        assertEquals("3 de Junio de 1986", p.fechaNacimiento());
    }
}