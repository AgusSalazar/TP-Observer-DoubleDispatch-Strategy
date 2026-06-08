package ejercicio4;

public class Regular extends Cliente{
    public Regular(String nombre) {
        super(nombre);
    }

    @Override
    public float calcularCosto(ProductoFisico productoFisico) {
        return productoFisico.precio() * productoFisico.peso();
    }

    @Override
    public float calcularCosto(ServicioDigital servicioDigital) {
        return 0;
    }

    @Override
    public float calcularImpuesto(ProductoFisico productoFisico) {
        return productoFisico.precio() * productoFisico.iva();
    }

    @Override
    public float calcularImpuesto(ServicioDigital servicioDigital) {
        return servicioDigital.precio() * 0.10f;
    }
}
