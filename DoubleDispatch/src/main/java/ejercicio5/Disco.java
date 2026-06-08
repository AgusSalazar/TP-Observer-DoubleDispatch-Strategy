package ejercicio5;

public class Disco extends Articulo {
    private int anioBanda;

    public Disco(String nombre, Condicion condicion, int anioBanda) {
        super(nombre, condicion);
        this.anioBanda = anioBanda;
    }

    int anioBanda() { return anioBanda; }

    // Disco: Si su condición es deteriorada y la banda musical es menor a 1980, no
    //se puede prestar. Si su condición es deteriorada y la banda musical es mayor o igual
    //a 1980, se le resta 1 día al cálculo de días ( mínimo 1 día). En otra condición 3 días
    //si el año de creación de la banda musical es menor a 1980, 5 días en otro caso.
    @Override
    public void calcularCantDias(Prestamo prestamo) {
        this.condicion.calcularDiasParaDisco(this, prestamo);
    }
}
