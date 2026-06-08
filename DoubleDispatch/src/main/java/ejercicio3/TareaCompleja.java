package ejercicio3;

import java.util.ArrayList;
import java.util.List;

// solo las HU se componen de tareas
public abstract class TareaCompleja implements ItemDeProyecto {
    public static final String VALIDA_HISTORIA_EPICA = "Solo se pueden agregar Spikes y Desarrollo";
    public static final String VALIDA_HISTORIA = "Solo tareas de desarrollo se permiten en una historia de usuario";
    public static final String VALIDA_EPICA = "Solo spikes se permiten en una epica";
    public static final String VALIDA_TAREA_COMPLEJA = "No puede crear TS o Spike como Tarea Compleja";
    private List<ItemDeProyecto> items;
    private int horasEstimadas;

    public TareaCompleja(int horasEstimadas) {
        this.horasEstimadas = horasEstimadas;
        items =  new ArrayList<>();
    }

    public void agregarItem(ItemDeProyecto item) {
        //Una historia de usuario solo puede tener tareas de desarrollo
        //Una Epica solo puede tener Apikes
        if (!this.seComponeDeTareas(item)) {
            throw new RuntimeException(VALIDA_HISTORIA_EPICA);
        }
        this.items.add(item);
    }


    @Override
    public int horasTotales() {
        int horasTotales = this.horasEstimadas;
        for (ItemDeProyecto item : items) {
            horasTotales += item.horasTotales();
        }
        return horasTotales;
    }

}