package ejercicio4.persistencia;

import ejercicio4.modelo.Observable;
import ejercicio4.modelo.Observador;
import ejercicio4.modelo.Registro;
import ejercicio4.modelo.Participante;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RegistroParticipanteJDBC implements Registro, Observable {
    String url = "jdbc:mysql://localhost:3306/participantes";
    String user = "root";
    String password = "teconlimon8";
    private Connection dbConn;
    private List<Observador> observadores;

    public RegistroParticipanteJDBC() throws SQLException {
        this.observadores = new ArrayList<>();
        this.dbConn = DriverManager.getConnection(url, user, password);
    }

    @Override
    public void guardar(Participante p){
        try {
            PreparedStatement st = dbConn.prepareStatement("insert into participantes(nombre, telefono, region, email) values(?,?,?,?)");
            try {
                st.setString(1, p.nombre());
                st.setString(2, p.telefono());
                st.setString(3, p.region());
                st.setString(4, p.email());
                st.executeUpdate();
                // notifico a los observadores
                this.notificar(p.email());
            } finally {
                st.close();
            }
        }catch(SQLException e){
            throw new RuntimeException("No se ha podido guardar el participante");
        }

    }

    @Override
    public void notificar(String email) {
        for(Observador o : observadores){
            o.update(email);
        }
    }

    @Override
    public void agregarObservador(Observador observador) {
        this.observadores.add(observador);
    }
}
