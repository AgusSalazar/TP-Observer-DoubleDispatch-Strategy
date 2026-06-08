package ejercicio4;

import java.util.List;

public abstract class Cliente {
    protected List<Producto> compra;
    protected String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public void agregarProducto(Producto producto) {
        this.compra.add(producto);
    }

    public List<Producto> compra() {
        return List.copyOf(compra);
    }

    public abstract float calcularCosto(ProductoFisico productoFisico);
    public abstract float calcularCosto(ServicioDigital servicioDigital);

    public abstract float calcularImpuesto(ProductoFisico productoFisico);
    public abstract float calcularImpuesto(ServicioDigital servicioDigital);

}