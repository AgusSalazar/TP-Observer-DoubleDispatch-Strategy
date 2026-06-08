package ejercicio5;

public interface Condicion {
    void calcularDiasParaLibro(Libro libro, Prestamo prestamo);
    void calcularDiasParaDisco(Disco disco, Prestamo prestamo);
    void calcularDiasParaRevista(Revista revista, Prestamo prestamo);
}
