package ejercicio2;

public interface Empleado {
    float calcularSalario();

    // primer despacho
    boolean puedeTenerA(Empleado empleado);

    //segundo despacho
    boolean empleadoDe(Director d);
    boolean empleadoDe(EmpleadoRegular er);
    boolean empleadoDe(MandoMedio mm);
}