package ejercicio1;

public class CorreoArgentino implements FormaEnvio {

    private int obtenerDistanciaDesdeCapital(String destino) {
        if (destino.equalsIgnoreCase("Viedma")) {
            return 800;
        }
        return 100;
    }

    @Override
    public double calcularCostoEnvio(String destino, double pesoTotal) {
        if (destino.equalsIgnoreCase("Capital Federal")) {
            return 500;
        }

        int kilometros = obtenerDistanciaDesdeCapital(destino);
        return 800 + (5 * kilometros);
    }
}