
import java.util.Scanner;

/**
 * Ejercicio 05: "Equipo de fútbol: Generar una solución que permita ingresar jugadores de fútbol; 
 * por cada jugador se debe solicitar:

Nombre el jugador
Posición en el campo de juego
Edad
Estatura
El ciclo de ingreso de información deberá terminar cuando el usuario lo decida. 
* Se debe imprimir el siguiente informe (usar una cadena de acumulación) :

Listado de Jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moisés Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Ángel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades:  26.8
Promedio de estaturas: 1.87"
 * @author Diego Loaiza
 * @version 1.0
 */

public class Ejercicio05_Equipo {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int edad, promE = 0, jugadores;
        String nombre, posicion, resultado;
        resultado = "Listado de Jugadores" + "\n";
        double altura, promA = 0;
        System.out.print("Cantidad de jugadores: ");
        jugadores = tcl.nextInt();
        for (int i = 1; i <= jugadores; i++) {
            System.out.println("JUGADOR #" + i);
            System.out.print("Nombre: ");
            nombre = tcl.next();
            System.out.print("Posicion: ");
            posicion = tcl.next();
            System.out.print("Edad: ");
            edad = tcl.nextInt();
            System.out.print("Estatura: ");
            altura = tcl.nextDouble();
            resultado += i + ". " + nombre + " -" + posicion + "-, edad " + edad + ", estatura " + altura + "\n";
            promE += edad;
            promA += altura;            
        }
        promE /= jugadores;
        promA /= jugadores;
        System.out.println(resultado);
        System.out.println("Promedio de edades: " + promE);
        System.out.println("Promedio de estaturas: " + promA + "m");
        
        
    }
}

/***
 * EVIDENCIA DEL RUN:
Cantidad de jugadores: 5
JUGADOR #1
Nombre: Alex
Posicion: Delantero
Edad: 20
Estatura: 1.70
JUGADOR #2
Nombre: Mario
Posicion: Arquero
Edad: 30
Estatura: 1.78
JUGADOR #3
Nombre: Carlos
Posicion: Mediocentro
Edad: 34
Estatura: 1.81
JUGADOR #4
Nombre: Hugo
Posicion: Defensa
Edad: 19
Estatura: 1.69
JUGADOR #5
Nombre: Charles
Posicion: Delantero
Edad: 32
Estatura: 1.76
Listado de Jugadores
1. Alex -Delantero-, edad 20, estatura 1.7
2. Mario -Arquero-, edad 30, estatura 1.78
3. Carlos -Mediocentro-, edad 34, estatura 1.81
4. Hugo -Defensa-, edad 19, estatura 1.69
5. Charles -Delantero-, edad 32, estatura 1.76

Promedio de edades: 27
Promedio de estaturas: 1.748m
 */