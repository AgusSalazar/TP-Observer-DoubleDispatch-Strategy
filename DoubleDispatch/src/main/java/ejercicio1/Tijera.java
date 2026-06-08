package ejercicio1;

public class Tijera implements Opcion{
    @Override
    public String contra(Opcion otraOp) {
        return otraOp.contraTijera();
    }

    @Override
    public String contraTijera() {
        return Jugada.EMPATE;
    }

    @Override
    public String contraPapel() {
        return Jugada.GANASTE;
    }

    @Override
    public String contraPiedra() {
        return Jugada.PERDISTE;
    }
}
