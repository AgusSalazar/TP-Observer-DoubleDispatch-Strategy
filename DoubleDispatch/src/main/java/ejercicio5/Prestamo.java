package ejercicio5;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicBoolean;

public class Prestamo {
    private Persona persona;
    private LocalDate fechaInicio;
    private LocalDate fechaDevolucion;
    private int cantidadDias;
    private Articulo articulo;

    public Prestamo(Persona persona, int cantidadDias, Articulo articulo) {
        this.persona = persona;
        this.cantidadDias = cantidadDias;
        this.articulo = articulo;

        this.articulo.calcularCantDias(this);

        this.fechaDevolucion = this.fechaInicio.plusDays(this.cantidadDias);
    }

    public double durancionPrestamo(Articulo articulo) {
        articulo.calcularCantDias(this);
        return cantidadDias;
    }

    private void validarDias(){
        if(this.cantidadDias <= 0){
            throw new RuntimeException("Error el libro no se encuentra prestado");
        }
    }

    void cantidadDias(int cantidadDias){
        this.cantidadDias = cantidadDias;
    }
    int cantidadDias() { return cantidadDias; }
    LocalDate fechaDevolucion() { return fechaDevolucion; }
}
