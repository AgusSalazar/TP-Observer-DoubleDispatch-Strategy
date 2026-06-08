package ejercicio4;

public class ProductoFisico implements Producto {
    private float precio;
    private float iva;
    private String nombre;
    int peso;

    public ProductoFisico(String nombre, float precio, int peso) {
        this.precio = precio;
        this.nombre = nombre;
        this.peso = peso;
        this.iva = 0.21f;
    }

    public float peso(){
        return this.peso;
    }

    public float iva(){
        return iva;
    }

    @Override
    public float precio() {
        return precio;
    }

    @Override
    public float costoEnvio(Cliente cliente) {
        return cliente.calcularCosto(this);
//        var costo = this.precio * peso;
//        if (tipo.equals(TipoCliente.CORPORATIVO)) {
//            return costo - (costo * 0.5f);
//        }
//        return costo;
    }

    @Override
    public float impuesto(Cliente cliente) {
        return cliente.calcularImpuesto(this);
//        return this.precio * iva;
    }
}
