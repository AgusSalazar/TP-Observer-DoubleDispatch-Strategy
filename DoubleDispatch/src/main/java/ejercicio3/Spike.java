package ejercicio3;

public class Spike extends Tarea{
    public Spike(int horasEstimadas) {
        super(horasEstimadas);
    }

    @Override
    public boolean seComponeDeTareas(ItemDeProyecto item) {
        return false;
    }

    @Override
    public boolean esComponenteDe(Desarrollo tarea) {
        return false;
    }

    @Override
    public boolean esComponenteDe(Epica tarea) {
        return true;
    }

    @Override
    public boolean esComponenteDe(Spike tarea) {
        return false;
    }

    @Override
    public boolean esComponenteDe(HistoriaUsuario tarea) {
        return false;
    }
}
