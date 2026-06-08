package ejercicio5;

import java.time.LocalDate;

public class Revista extends Articulo {
    private LocalDate fechaPublicacion;
    private int cantPaginas;

    public Revista(String nombre, Condicion condicion, LocalDate fechaPublicacion, int cantPaginas) {
        super(nombre, condicion);
        this.fechaPublicacion = fechaPublicacion;
        this.cantPaginas = cantPaginas;
    }

    int cantPaginas() { return cantPaginas; }
    LocalDate fechaPublicacion() { return fechaPublicacion; }

    // Revista: Sí su condición es deteriorada y si la fecha de publicación tiene más
    //de 10 años reduce 3 días y si no reduce 1 día (mínimo 1 día). En otra condición, 2
    //días si la cantidad de páginas es menor a 100, 3 días si es mayor a 100 y menor a
    //2000 y 5 días si páginas es mayor a 2000.
    @Override
    public void calcularCantDias(Prestamo prestamo) {
        this.condicion.calcularDiasParaRevista(this, prestamo);
    }
}
