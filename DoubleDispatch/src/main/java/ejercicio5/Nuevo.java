package ejercicio5;

public class Nuevo implements Condicion{
    @Override
    public void calcularDiasParaLibro(Libro libro, Prestamo prestamo) {
        int paginas = libro.cantPaginas();
        int dias = (paginas + 99) / 100;
        prestamo.cantidadDias(dias);
    }

    @Override
    public void calcularDiasParaDisco(Disco disco, Prestamo prestamo) {
        int dias = 0;
        if (disco.anioBanda() < 1980) {
            dias = 3;
        } else {
            dias = 5;
        }

        prestamo.cantidadDias(dias);
    }

    @Override
    public void calcularDiasParaRevista(Revista revista, Prestamo prestamo) {
        int pags = revista.cantPaginas();
        int dias = 0;

        if (pags < 100) {
            dias = 2;
        } else if (pags >= 100 && pags <= 2000) {
            dias = 3;
        } else {
            dias = 5;
        }
        prestamo.cantidadDias(dias);
    }
}
