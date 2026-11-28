
import java.util.Scanner;

/**
 * Ejercicio 07: "Factura de compras: Una empresa de comercialización de 
 * computadoras realiza el proceso de venta haciendo un descuento 
 * por tipo de cliente:

Si es cliente tipo 1 hay un descuento del 10%
Si es cliente tipo 2 hay un descuento del 20%
En caso de que sea otro tipo de cliente, no hay descuento.
Generar un proceso que permita ingresar 7 ventas: por cada venta 0
* preguntar los siguientes datos:

Nombre del cliente
Costo de la computadora (solo se vende una computadora por transacción)
Tipo de cliente
Presentar el siguiente informe:

Cliente tipo 1, compra computadora con precio $100"
 * @author Diego Loaiza
 * @version 1.0
 */

public class Ejercicio07_Factura {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int tipo;
        String resultado;
        double precio, descuento, total;
        System.out.print("Costo de la computadora: $");
        precio = tcl.nextDouble();
        System.out.print("Tipo de cliente: ");
        tipo = tcl.nextInt();
        switch (tipo) {
            case 1: 
                descuento = precio * 0.1;
                break;
            case 2: 
                descuento = precio * 0.2;
                break;
            default:
                descuento = 0;
                break;
                
        }
        total = precio - descuento;
        resultado = "Cliente tipo " +  tipo + ", compra computadora con precio $" + total;
        System.out.println(resultado);
    }
}

/***
 * EVIDENCIA DEL RUN:
Costo de la computadora: $150
Tipo de cliente: 2
Cliente tipo 2, compra computadora con precio $120.0
BUILD SUCCESSFUL (total time: 6 seconds)
 */