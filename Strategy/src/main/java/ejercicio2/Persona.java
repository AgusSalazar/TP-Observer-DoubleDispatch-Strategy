package ejercicio2;

import java.time.LocalDate;

public class Persona {
    private String nombre;
    private LocalDate fechaNacimiento;
    private FormatoFecha formato;

    public Persona(String nombre, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.formato = new FormatoCorto();
    }

    void formato(FormatoFecha formato) {
        this.formato = formato;
    }

    public String fechaNacimiento() {
        return this.formato.formatear(this.fechaNacimiento);
    }
}
