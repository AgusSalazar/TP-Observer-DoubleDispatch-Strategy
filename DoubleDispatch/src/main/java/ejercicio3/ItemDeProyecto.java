package ejercicio3;

public interface ItemDeProyecto {
    int horasTotales();

    // primer despacho
    boolean seComponeDeTareas(ItemDeProyecto item);

    // segundo despacho
    boolean esComponenteDe(Desarrollo tarea);
    boolean esComponenteDe(Epica tarea);
    boolean esComponenteDe(Spike tarea);
    boolean esComponenteDe(HistoriaUsuario tarea);
}