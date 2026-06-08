package ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Carrito {
    private List<Producto> productos;
    private FormaEnvio estrategiaEnvio;
    private String destino;

    public Carrito(String destino) {
        this.destino = destino;
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        this.productos.add(p);
    }

    public void setFormaEnvio(FormaEnvio formaEnvio) {
        this.estrategiaEnvio = formaEnvio;
    }

    private double calcularSubtotal() {
        double subtotal = 0;
        for (Producto p : productos) {
            subtotal += p.getPrecio();
        }
        return subtotal;
    }

    private double calcularPesoTotal() {
        double pesoTotal = 0;
        for (Producto p : productos) {
            pesoTotal += p.getPeso();
        }
        return pesoTotal;
    }

    public double calcularCostoTotal() {
        if (estrategiaEnvio == null) {
            throw new RuntimeException("Debe seleccionar una forma de envio antes de calcular el total");
        }

        double subtotalProductos = this.calcularSubtotal();
        double costoEnvio = estrategiaEnvio.calcularCostoEnvio(this.destino, this.calcularPesoTotal());

        return subtotalProductos + costoEnvio;
    }
}