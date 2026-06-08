package ejercicio2;

public class MandoMedio extends EmpleadoJerarquico {
    public MandoMedio(String nombre, float salario) {
        super(nombre, salario);
    }


    @Override
    public boolean puedeTenerA(Empleado empleado) {
        return empleado.empleadoDe(this);
    }

    @Override
    public boolean empleadoDe(Director d) {
        return true;
    }

    @Override
    public boolean empleadoDe(EmpleadoRegular er) {
        return false;
    }

    @Override
    public boolean empleadoDe(MandoMedio mm) {
        return false;
    }

}
