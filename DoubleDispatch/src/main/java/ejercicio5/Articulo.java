package ejercicio5;

public abstract class Articulo {
    protected String nombre;
    protected Condicion condicion;

    public Articulo(String nombre, Condicion condicion) {
        this.nombre = nombre;
        this.condicion = condicion;
    }

    public abstract void calcularCantDias(Prestamo prestamo);

}
