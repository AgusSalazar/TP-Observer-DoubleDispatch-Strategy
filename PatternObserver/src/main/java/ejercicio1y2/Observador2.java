package ejercicio1y2;

/*
Otro que imprima en consola cada vez que se lea la temperatura. Si la temperatura
es menor a 12 grados, debe imprimir: “Hace frio, se encenderá la caldera”. Si la temperatura
es mayor a 17 grados, debe imprimir: “Hace calor, se encenderá el aire acondicionado”.
 */

public class Observador2 implements Observador {

    @Override
    public void update(String temp) {
        try{
            String nroTexto = temp.split(" ")[0];
            double tempValor = Double.parseDouble(nroTexto);

            if(tempValor < 12){
                System.out.println("¡Hace frio, se encenderá la caldera!");
            }
            if(tempValor > 17){
                System.out.println("¡Hace calor, se encenderá el aire acondicionado!");
            }if(tempValor >= 12 &&  tempValor <= 17){
                System.out.println("¡Esta templado!");
            }
        }catch(Exception e){
            System.out.println("Error al imprimir la temperatura");
        }
    }
}
