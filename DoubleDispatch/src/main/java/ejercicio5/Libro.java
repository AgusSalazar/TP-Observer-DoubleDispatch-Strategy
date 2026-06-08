package ejercicio5;

public class Libro extends Articulo {
    private int cantPaginas;

    public Libro(String nombre, Condicion condicion, int cantPaginas) {
        super(nombre, condicion);
        this.cantPaginas = cantPaginas;
    }

    int cantPaginas() { return cantPaginas; }

    //Libro: 1 día cada 100 páginas, redondeando hacia arriba.
    @Override
    public void calcularCantDias(Prestamo prestamo) {
        this.condicion.calcularDiasParaLibro(this, prestamo);
    }
}
