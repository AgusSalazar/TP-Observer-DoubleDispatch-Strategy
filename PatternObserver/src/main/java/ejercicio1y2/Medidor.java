package ejercicio1y2;

import java.util.ArrayList;
import java.util.List;

public class Medidor implements Observable{
    private String temperatura;
    private ClimaOnline clima;
    private List<Observador> observadores;

    public Medidor(ClimaOnline clima) {
        this.observadores = new ArrayList<>();
        this.clima = clima;
    }

    public String leerTemperatura() {
        this.temperatura = this.clima.temperatura();
        this.notificar(this.temperatura);
        return this.temperatura;
    }

    @Override
    public void notificar(String temp) {
        for(Observador o: observadores){
            o.update(temp);
        }
    }

    @Override
    public void agregarObservador(Observador o) {
        observadores.add(o);
    }

    @Override
    public void removeObservador(Observador o) {
        this.observadores.remove(o);
    }
}
