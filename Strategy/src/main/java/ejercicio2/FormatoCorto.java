package ejercicio2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FormatoCorto implements FormatoFecha {
    @Override
    public String formatear(LocalDate fecha) {
        DateTimeFormatter formateador = DateTimeFormatter.ofPattern("d-MM-yyyy");
        return fecha.format(formateador);
    }
}
