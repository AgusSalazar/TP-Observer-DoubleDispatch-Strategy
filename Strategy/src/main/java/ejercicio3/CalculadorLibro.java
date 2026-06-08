package ejercicio3;

public class CalculadorLibro implements CalculadorPrecio {
    @Override
    public double calcularPrecioFinal(double precio) {
        double impuestos = 0.1;
        double descuentos = 0.1;
        boolean envioGratis = (precio > 100);

        double total = precio * (1 + impuestos) * (1 - descuentos);
        if (envioGratis) {
            total -= 10;
        }
        return total;
    }
}
