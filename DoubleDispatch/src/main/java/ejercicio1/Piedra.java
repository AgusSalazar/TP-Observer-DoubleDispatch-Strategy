package ejercicio1;

public class Piedra implements Opcion{

    @Override
    public String contra(Opcion otraOp) {
        return otraOp.contraPiedra();
    }

    @Override
    public String contraTijera() {
        return Jugada.GANASTE;
    }

    @Override
    public String contraPapel() {
        return Jugada.PERDISTE;
    }

    @Override
    public String contraPiedra() {
        return Jugada.EMPATE;
    }
}
