package ejercicio1y2;

public interface Observable {
    void notificar(String temp);
    void agregarObservador(Observador o);
    void removeObservador(Observador o);
}
