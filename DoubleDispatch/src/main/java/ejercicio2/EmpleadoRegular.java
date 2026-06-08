package ejercicio2;

public class EmpleadoRegular implements Empleado {
    private final String nombre;
    private float salario;

    public EmpleadoRegular(String nombre, float salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public float salario() {
        return this.salario;
    }

    @Override
    public float calcularSalario() {
        return this.salario;
    }

    @Override
    public boolean puedeTenerA(Empleado empleado) {
        return false;
    }

    @Override
    public boolean empleadoDe(Director d) {
        return false;
    }

    @Override
    public boolean empleadoDe(EmpleadoRegular er) {
        return false;
    }

    @Override
    public boolean empleadoDe(MandoMedio mm) {
        return true;
    }

}