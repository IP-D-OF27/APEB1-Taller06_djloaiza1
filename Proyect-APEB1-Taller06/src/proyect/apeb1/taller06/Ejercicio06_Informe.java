
import java.util.Scanner;

/**
 * Ejercicio 06: "nforme de notas: Generar un programa Java que permita ingresar
 * 4 estudiantes; por cada uno de ellos ingresa el nombre del estudiante, 
 * el promedio de ciclo. Presentar el siguiente informe

NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Estudiante 1            10              Aprobado
Estudiante 2            6.9             Reprobado
Estudiante 3            7               Aprobado
Estudiante 4            5               Reprobado
Atención : con base al valor del promedio, usted debe asignar en cada registro 
* el ESTADO de: Aprobado o Reprobado . (
* Nota: se reprueba cuando la nota es menor a 7 pts.)
 * @author Diego Loaiza
 * @version 1.0
 */

public class Ejercicio06_Informe {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double prom;
        String nombre, resultado, estado;
        resultado = "NOMBRE DEL ESTUDIANTE\t" +  "PROMEDIO\t" + "ESTADO" + "\n";
        for (int i = 1; i <= 4; i++) {
            System.out.println("ESTUDIANTE #" + i);
            System.out.print("Nombre: ");
            nombre = tcl.next();
            System.out.print("Promedio: ");
            prom = tcl.nextDouble();
            if (prom < 7)
                estado = "Reprobado";
            else
                estado = "Aprobado";
            resultado += nombre + "\t\t\t" + prom + "\t\t" + estado + "\n";           
        }
        System.out.println(resultado);
    }
}

/***
 * EVIDENCIA DEL RUN:
ESTUDIANTE #1
Nombre: Luis
Promedio: 8
ESTUDIANTE #2
Nombre: Carlos
Promedio: 5.78
ESTUDIANTE #3
Nombre: Javier
Promedio: 9.8
ESTUDIANTE #4
Nombre: Mark
Promedio: 4
NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Luis                    8.0		Aprobado
Carlos			5.78		Reprobado
Javier			9.8		Aprobado
Mark			4.0		Reprobado

BUILD SUCCESSFUL (total time: 46 seconds)

 */