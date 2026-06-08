package ejercicio2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmpleadoTest {

    @Test
    public void calculoSalarial() {
        var director = new Director("director", 1500);
        var mandoMedio = new MandoMedio("mandoMedio", 500);
        var empleadoRegular = new EmpleadoRegular("empleadoRegular", 100);
        director.agregarEmpleado(mandoMedio);
        mandoMedio.agregarEmpleado(empleadoRegular);
        var laserX = new LaserX(director);
        assertEquals(2100, laserX.masaSalarial());
    }


    @Test
    public void directorNoPuedeSerJefeDeJunior() {
        var director = new Director("director1", 1000);
        var empleadoRegular = new EmpleadoRegular("empleadoRegular", 100);

        var e = assertThrows(RuntimeException.class, () -> {
            director.agregarEmpleado(empleadoRegular);
        });

        assertEquals(EmpleadoJerarquico.ASIGNACION_EMPLEADO_INVALIDA, e.getMessage());
    }

    @Test
    public void mandoMedioNoPuedeSerJefeDeDirector() {
        var director = new Director("director1", 1000);
        var mandoMedio = new MandoMedio("mandoMedio", 500);
        var e = assertThrows(RuntimeException.class, () -> {
            mandoMedio.agregarEmpleado(director);
        });

        assertEquals(EmpleadoJerarquico.ASIGNACION_EMPLEADO_INVALIDA, e.getMessage());
    }

    @Test
    public void directorPuedeSerJefeDeMandoMedio() {
        var director = new Director("director1", 1000);
        var mandoMedio = new MandoMedio("mandoMedio", 500);
        director.agregarEmpleado(mandoMedio);
        assertTrue(director.puedeTenerA(mandoMedio));
    }

    @Test
    public void mandoMedioPuedeSerJefeDeJunior() {
        var mandoMedio = new MandoMedio("mandoMedio", 500);
        var empleadoRegular = new EmpleadoRegular("empleadoRegular", 100);
        mandoMedio.agregarEmpleado(empleadoRegular);
        assertTrue(mandoMedio.puedeTenerA(empleadoRegular));
    }
}