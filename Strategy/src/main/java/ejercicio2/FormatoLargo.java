package ejercicio2;

import java.time.LocalDate;
import java.util.Locale;

public class FormatoLargo implements FormatoFecha {
    @Override
    public String formatear(LocalDate fecha) {
        int dia = fecha.getDayOfMonth();
        int anio = fecha.getYear();

        String mes = fecha.getMonth().getDisplayName(
                java.time.format.TextStyle.FULL,
                new Locale("es", "AR")
        );
        mes = mes.substring(0, 1).toUpperCase() + mes.substring(1);

        return dia + " de " + mes + " de " + anio;
    }
}