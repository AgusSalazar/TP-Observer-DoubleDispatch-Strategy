package ejercicio3;

public class Producto {
    private double precio;
    private CalculadorPrecio calculador;

    public Producto(double precio, CalculadorPrecio calculador) {
        this.precio = precio;
        this.calculador = calculador;
    }

    public double precioFinal() {
        return this.calculador.calcularPrecioFinal(this.precio);
    }
}
