
import java.util.Scanner;
import java.util.Random;
/**
 * Ejercicio 01: "Adivina un número: Dada la dinámica de juego computacional, 
 * programar una solución que genere un número entero aleatorio entre 1-N , 
 * y solicita al usuario lo adivine; dé pistas si es que el usuario falla, 
 * advirtiendo la cantidad de intentos restantes. Si es que no logra adivinar, 
 * muestre el mensaje "GAME OVER" ."
 * @author Diego Loaiza
 * @version 1.0
 */

public class Ejercicio01_AdivinaNumero {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        Random ale = new Random();
        int numAle = ale.nextInt(11);
        int cont, resto;
        int numAdv = 0;
        System.out.println("Numero de intentos");
        int intentos = tcl.nextInt();
        while(cont <= intentos){
            System.out.print("Adivina: ");
            numAdv = tcl.nextInt();
            cont ++;
            if (numAdv == numAle){
                System.out.println("Felicidades");
                break;
            }
            else{
                System.out.println("No adivinaste");
                resto = intentos - cont;
                System.out.println("Te quedan " + resto + " intentos");
            }
                       
        }
    }
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */