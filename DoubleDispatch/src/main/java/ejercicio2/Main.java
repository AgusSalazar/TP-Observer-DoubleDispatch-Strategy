package ejercicio2;

public class Main {
    public static void main(String[] args) {
        var director1 = new Director("unDirector", 100);
        var mandoMedio = new MandoMedio("mandoMedio", 50);
        director1.agregarEmpleado(mandoMedio);
        var empleadoRegular = new EmpleadoRegular("empleadoRegular", 100);
        mandoMedio.agregarEmpleado(empleadoRegular);
        new LaserX(director1).imprimirCostoSalarial();
    }
}