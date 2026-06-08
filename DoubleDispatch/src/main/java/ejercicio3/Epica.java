package ejercicio3;

public class Epica extends TareaCompleja {

    public Epica(int horasEstimadas) {
        super(horasEstimadas);
    }

    @Override
    public boolean seComponeDeTareas(ItemDeProyecto item) {
        return item.esComponenteDe(this);
    }

    @Override
    public boolean esComponenteDe(Desarrollo tarea) {
        return false;
    }

    @Override
    public boolean esComponenteDe(Epica tarea) {
        return false;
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
