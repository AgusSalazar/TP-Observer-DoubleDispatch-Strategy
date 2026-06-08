package ejercicio4;

public class Corporativo extends Cliente {

    public Corporativo(String nombre) {
        super(nombre);
    }

    @Override
    public float calcularCosto(ProductoFisico productoFisico) {
        var costo = productoFisico.precio() * productoFisico.peso();
        return costo - (costo * 0.5f);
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
        return 0;
    }
}
