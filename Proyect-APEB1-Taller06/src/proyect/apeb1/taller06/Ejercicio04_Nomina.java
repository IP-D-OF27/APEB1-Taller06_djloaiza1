
import java.util.Scanner;

/**
 * Ejercicio 04: "Problema04
Nómina empresa: Realizar un programa Java que permita pedir por teclado el nombre de 5 empleados. 
* Por cada empleado se debe solicitar el nombre, número de días trabajados y costo del día de trabajo. 
* Calcular el valor a cancelar por la empresa para cada empleado. Presentar un informe como el siguiente:

NOMBRE	NUMERO DE DÍAS TRABAJADOS	COSTO DEL DÍA	CANTIDAD A CANCELAR
Nombre 1	        10	        2,5 $               25 $
Nombre 2                11              2 dólares           22 dólares
Nombre 3                9               $3                  27 dólares
Nombre 4                5               4 dólares           20 $
Nombre 5                12              2 dólares           24 dólares"* 

 * @author Diego Loaiza
 * @version 1.0
 */

public class Ejercicio04_Nomina {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int cant = 5, dias;
        String nombre;
        double precio, total;
        for (int i = 1; i <= cant; i++){
            System.out.println("EMPLEADO #" + i);
            System.out.print("Empleado: " );
            nombre = tcl.next();
            System.out.print ("Dias trabajados: ");
            dias = tcl.nextInt();
            System.out.print("Costo por dia de trabajo: $");
            precio = tcl.nextDouble();
            total = dias * precio;
            System.out.println("Total a pagar: $" + total);
        }
            
        
    }
}

/***
 * EVIDENCIA DEL RUN:
EMPLEADO #1
Empleado: Diego
Dias trabajados: 10
Costo por dia de trabajo: $5
Total a pagar: $50.0
EMPLEADO #2
Empleado: Andy
Dias trabajados: 3
Costo por dia de trabajo: $10
Total a pagar: $30.0
EMPLEADO #3
Empleado: Sofia
Dias trabajados: 5
Costo por dia de trabajo: $15
Total a pagar: $75.0
EMPLEADO #4
Empleado: Maria
Dias trabajados: 7
Costo por dia de trabajo: $7
Total a pagar: $49.0
EMPLEADO #5
Empleado: Mateo
Dias trabajados: 20
Costo por dia de trabajo: $10
Total a pagar: $200.0
BUILD SUCCESSFUL (total time: 1 minute 50 seconds)
 */