package ejercicio1y2;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class WeatherChannelService implements ClimaOnline {
    private static final String API_KEY = "b4d0a007c4197009c7a43db77f70d144";
    private static final String URL_API = "https://api.openweathermap.org/data/2.5/weather?q=Viedma,Argentina&units=metric&APPID=" + API_KEY;

    @Override
    public String temperatura() {
        try {
            URL url = new URL(URL_API);
            HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
            conexion.setRequestMethod("GET");

            if (conexion.getResponseCode() != 200) {
                throw new RuntimeException("Error HTTP: " + conexion.getResponseCode());
            }

            BufferedReader in = new BufferedReader(new InputStreamReader(conexion.getInputStream()));
            StringBuilder respuestaString = new StringBuilder();
            String linea;
            while ((linea = in.readLine()) != null) {
                respuestaString.append(linea);
            }
            in.close();
            conexion.disconnect();

            JsonObject jsonCompleto = JsonParser.parseString(respuestaString.toString()).getAsJsonObject();

            JsonObject objetoMain = jsonCompleto.getAsJsonObject("main");
            double temp = objetoMain.get("temp").getAsDouble();

            return temp + " c";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error al obtener la temperatura";
        }
    }
}
