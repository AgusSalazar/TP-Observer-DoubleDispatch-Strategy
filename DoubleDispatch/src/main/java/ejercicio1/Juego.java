package ejercicio1;

import java.util.Random;
import java.util.Scanner;

public class Juego {
    private Opcion[] opciones = {new Piedra(), new Papel(), new Tijera()};
    private Scanner scanner = new Scanner(System.in);

    public void iniciar() {
        boolean continuar = true;
        while (continuar) {
            Opcion eleccionUsuario = elegirElementoUsuario(scanner);
            if(eleccionUsuario == null) {
                System.out.println("La opcion ingresada no es valida!");
                continue;
            }
            Opcion eleccionComputadora = elegirElementoComputadora(opciones);

            System.out.println("Tu elección: " + eleccionUsuario.getClass().getSimpleName().toLowerCase());
            System.out.println("Elección de la computadora: " + eleccionComputadora.getClass().getSimpleName().toLowerCase());

            System.out.println(new Jugada().jugar(eleccionUsuario, eleccionComputadora));

            continuar = preguntarSiQueremosContinuar();
        }

        System.out.println("¡Hasta pronto!");
        scanner.close();
    }

    private Opcion elegirElementoUsuario(Scanner scanner) {
        System.out.println("Elige una opción: piedra, papel o tijera");
        String eleccion = scanner.nextLine().toLowerCase();
        Opcion elegido;
        switch(eleccion){
            case "tijera":
                elegido = new Tijera();
                break;
            case "piedra":
                elegido = new Piedra();
                break;
            case "papel":
                elegido = new Papel();
                break;
            default:
                elegido = null;
        }
        return elegido;
    }

    private Opcion elegirElementoComputadora(Opcion[] opciones) {
        Random random = new Random();
        int indice = random.nextInt(3);
        return opciones[indice];
    }

    private boolean preguntarSiQueremosContinuar() {
        System.out.println("¿Desea continuar? s/n");
        Scanner scanner = new Scanner(System.in);
        String respuesta = scanner.nextLine();
        return respuesta.toLowerCase().charAt(0) == 's';
    }
}