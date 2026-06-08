package ejercicio1;

public interface Opcion {
    // Primer despacho
    String contra(Opcion otraOp);
    // Segundo despacho
    String contraTijera();
    String contraPapel();
    String contraPiedra();
}
