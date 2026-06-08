package ejercicio4.modelo;

public interface Observable {
    void notificar(String email);
    void agregarObservador(Observador observador);
}
