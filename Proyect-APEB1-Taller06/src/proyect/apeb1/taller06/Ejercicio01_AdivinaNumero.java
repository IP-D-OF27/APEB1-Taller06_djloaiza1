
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
        int cont=0, resto;
        int numAdv = 0;
        System.out.print("Numero de intentos: ");
        int intentos = tcl.nextInt();
        while(cont < intentos){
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
        if (numAle != numAdv)
            System.out.println("Game Over!!");
    }
}

/***
 * EVIDENCIA DEL RUN:
Numero de intentos: 4
Adivina: 1
No adivinaste
Te quedan 3 intentos
Adivina: 1
No adivinaste
Te quedan 2 intentos
Adivina: 1
No adivinaste
Te quedan 1 intentos
Adivina: 2
No adivinaste
Te quedan 0 intentos
Game Over!!
BUILD SUCCESSFUL (total time: 4 seconds)
 */