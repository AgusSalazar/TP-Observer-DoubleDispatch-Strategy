package ejercicio3;

public class CalculadorMedicina implements CalculadorPrecio {
    @Override
    public double calcularPrecioFinal(double precio) {
        double impuestos = 0;
        double descuentos = 0;

        if (precio > 50) {
            descuentos = 0.1;
        }

        boolean envioGratis = (precio > 100);

        double total = precio * (1 + impuestos) * (1 - descuentos);
        if (envioGratis) {
            total -= 10;
        }
        return total;
    }
}
