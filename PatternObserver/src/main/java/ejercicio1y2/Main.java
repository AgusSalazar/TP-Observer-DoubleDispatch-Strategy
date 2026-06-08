package ejercicio1y2;

public class Main {     // MODIFICAR PARA PROBAR LOS OBSERVERS
    public static void main(String[] args) {
        String archivo = "Historial_tempretura.txt";
        ClimaOnline servicioClima = new WeatherChannelService();
        Observador ob1 = new Observador1(archivo);
        Medidor medidor = new Medidor(servicioClima);
        medidor.agregarObservador(ob1);

        System.out.println("Conectando con el servicio web...");
        String temperaturaActual = medidor.leerTemperatura();
        System.out.println("La temperatura actual en Viedma es: " + temperaturaActual);

        Observador ob2 = new Observador2();
        medidor.agregarObservador(ob2);
        System.out.println("\nHaciendo la segunda lectura...");
        String temp2 = medidor.leerTemperatura();
    }
}
