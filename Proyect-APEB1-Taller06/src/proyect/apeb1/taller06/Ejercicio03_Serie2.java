/**
 * Ejercicio 03: "Serie numérica 2: Realice un programa Java que permita presentar en pantalla la siguiente secuencia: 5/10 10/12 15/14 20/16 25/18 30/20"
 * @author Diego Loaiza
 * @version 1.0
 */

public class Ejercicio03_Serie2 {
    public static void main(String[] args) {
        int numerador = 5, denominador = 10;
        for (int i = 1; i <= 6; i++) {
            System.out.println(numerador + "/" + denominador);
            numerador += 5;
            denominador += 2;
        }
            
        
    }
}

/***
 * EVIDENCIA DEL RUN:
5/10
10/12
15/14
20/16
25/18
30/20
BUILD SUCCESSFUL (total time: 0 seconds)
 */