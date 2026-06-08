package ejercicio5;

import java.util.ArrayList;
import java.util.List;

public class Persona {
    private String nombre;
    private String dni;
    private List<Prestamo> prestamos;


    public Persona(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
        this.prestamos = new ArrayList<>();
    }
}
