package ejercicio3;

public abstract class Tarea implements ItemDeProyecto {
    protected static final String VALIDA_TAREA_SIMPLE = "No puede crear una Epica o HS como tarea simple";
    protected int horasEstimadas;

    public Tarea(int horasEstimadas) {
        this.horasEstimadas = horasEstimadas;
    }

    @Override
    public int horasTotales() {
        return this.horasEstimadas;
    }


}