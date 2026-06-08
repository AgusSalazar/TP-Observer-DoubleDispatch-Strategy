package ejercicio5;

import java.time.LocalDate;

public class Deteriorado implements Condicion{
    @Override
    public void calcularDiasParaLibro(Libro libro, Prestamo prestamo) {
        int paginas = libro.cantPaginas();
        int dias = (paginas + 99) / 100;

        prestamo.cantidadDias(dias);
    }

    @Override
    public void calcularDiasParaDisco(Disco disco, Prestamo prestamo) {
        if (disco.anioBanda() < 1980) {
            throw new RuntimeException("El disco no se puede prestar");
        }
        int dias = 5 - 1;
        prestamo.cantidadDias(dias);
    }

    @Override
    public void calcularDiasParaRevista(Revista revista, Prestamo prestamo) {
        int dias = 0;
        int pags = revista.cantPaginas();

        if (pags < 100) {
            dias = 2;
        } else if (pags >= 100 && pags <= 2000) {
            dias = 3;
        } else {
            dias = 5;
        }

        int anioActual = LocalDate.now().getYear();
        int anioPublicacion = revista.fechaPublicacion().getYear();
        int antiguedad = anioActual - anioPublicacion;

        int reduccion = 0;
        if (antiguedad > 10) {
            reduccion = 3;
        } else {
            reduccion = 1;
        }

        int diasFinales = dias - reduccion;
        if (diasFinales < 1) {
            diasFinales = 1;
        }
        prestamo.cantidadDias(diasFinales);
    }

}
