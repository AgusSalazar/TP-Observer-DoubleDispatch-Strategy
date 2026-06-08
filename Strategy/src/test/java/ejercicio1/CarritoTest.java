package ejercicio1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CarritoTest {

    @Test
    public void testEnvioPorColectivoSur() {
        Carrito carrito = new Carrito("Rosario");
        carrito.agregarProducto(new Producto("Monitor", 10000, 5));
        carrito.agregarProducto(new Producto("Gabinete", 5000, 30));

        carrito.setFormaEnvio(new ColectivoSur());
        double costo = carrito.calcularCostoTotal();

        assertEquals(20000.0, costo);
    }

    @Test
    public void testEnvioPorCorreoArgentino() {
        Carrito carrito = new Carrito("Viedma");
        carrito.agregarProducto(new Producto("Teclado", 2500, 1.5));

        carrito.setFormaEnvio(new CorreoArgentino());
        double costo =  carrito.calcularCostoTotal();

        assertEquals(7300.0, costo);
    }
}
