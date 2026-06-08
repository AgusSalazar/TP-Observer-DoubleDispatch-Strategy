package ejercicio1;

public class Papel implements Opcion{
    @Override
    public String contra(Opcion otraOp) {
        return otraOp.contraPapel();
    }

    @Override
    public String contraTijera() {
        return Jugada.PERDISTE;
    }

    @Override
    public String contraPapel() {
        return Jugada.EMPATE;
    }

    @Override
    public String contraPiedra() {
        return Jugada.GANASTE;
    }
}
