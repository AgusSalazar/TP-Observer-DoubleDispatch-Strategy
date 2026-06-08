package ejercicio4.persistencia;

import ejercicio4.modelo.Notificador;
import ejercicio4.modelo.Observador;

public class ObservadorEmail implements Observador {
    private Notificador notificador;

    public ObservadorEmail(Notificador notificador) {
        this.notificador = notificador;
    }

    @Override
    public void update(String gmail) {
        this.notificador.notificar(gmail);
    }
}
