package ejercicio3;

public class CalculadorAlimento implements CalculadorPrecio {
    @Override
    public double calcularPrecioFinal(double precio) {
        double impuestos = 0.05;
        double descuentos = 0;

        if (precio > 100) {
            descuentos = 0.15;
        }

        boolean envioGratis = (precio > 200);

        double total = precio * (1 + impuestos) * (1 - descuentos);
        if (envioGratis) {
            total -= 10;
        }
        return total;
    }
}