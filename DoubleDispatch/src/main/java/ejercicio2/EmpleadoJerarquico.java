package ejercicio2;

import java.util.ArrayList;
import java.util.List;

public abstract class EmpleadoJerarquico implements Empleado {
    public static final String ASIGNACION_EMPLEADO_INVALIDA = "EL empleado no esta a su cargo";
    private final String nombre;
    private List<Empleado> empleados;
    private float salario;

    public EmpleadoJerarquico(String nombre, float salario) {
        this.nombre = nombre;
        this.salario = salario;
        this.empleados = new ArrayList<>();
    }

    // uso el primer despacho
    public void agregarEmpleado(Empleado empleado) {
        if (!this.puedeTenerA(empleado)) {
            throw  new RuntimeException(ASIGNACION_EMPLEADO_INVALIDA);
        }
        this.empleados.add(empleado);
    }

    @Override
    public float calcularSalario() {
        float total = this.salario;
        for (Empleado m : empleados) {
            total += m.calcularSalario();
        }
        return total;
    }
}
