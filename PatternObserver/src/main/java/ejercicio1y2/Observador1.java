package ejercicio1y2;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Observador1 implements Observador {
    private String archivo;

    public  Observador1(String Archivo) {
        this.archivo = Archivo;
    }

    @Override
    public void update(String temp) {
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String fechaFormateada = ahora.format(formato);

        try (FileWriter fw = new FileWriter(archivo, true);
             PrintWriter pw = new PrintWriter(fw)) {

            pw.println("Fecha: " + fechaFormateada + " -> Temperatura: " + temp);
            System.out.println("Lectura guardada!");

        } catch (Exception e) {
            System.out.println("Error al escribir en el archivo:" + e.getMessage());
        }
    }

}
