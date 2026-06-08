package ejercicio1;

public class ColectivoSur implements FormaEnvio {
    @Override
    public double calcularCostoEnvio(String destino, double pesoTotal) {
        double costoBase = 0;
        if (destino.equalsIgnoreCase("Capital Federal")) {
            costoBase = 1000;
        } else if (destino.equalsIgnoreCase("Buenos Aires")) {
            costoBase = 1500;
        } else {
            costoBase = 3000;
        }

        double adicional = 0;
        if (pesoTotal > 5 && pesoTotal <= 30) {
            adicional = 500;
        } else if (pesoTotal > 30) {
            adicional = 2000;
        }

        return costoBase + adicional;
    }
}