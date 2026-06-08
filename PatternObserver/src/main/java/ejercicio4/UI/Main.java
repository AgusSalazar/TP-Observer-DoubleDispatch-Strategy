package ejercicio4.UI;
import ejercicio4.modelo.Notificador;
import ejercicio4.modelo.Observador;
import ejercicio4.persistencia.*;
import java.awt.*;
import java.sql.SQLException;


public class Main {
    public static void main(String[] args) throws SQLException {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Notificador notificador = new MailNotificador();
                    Observador obEmail= new ObservadorEmail(notificador);
                    var registro = new RegistroParticipanteJDBC();
                    registro.agregarObservador(obEmail);
                    new Ventana(registro);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        });
    }
}

