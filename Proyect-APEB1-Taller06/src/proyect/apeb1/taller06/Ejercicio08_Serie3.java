/**
 * Ejercicio 08: "Serie numérica 3: Generar e imprimir la siguiente serie y 
 * su sumatoria:
 * sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)"
 * @author Diego Loaiza
 * @version 1.0
 */

public class Ejercicio08_Serie3 {
    public static void main(String[] args) {
        double suma = 0;
        String resultado = "";
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0){
                resultado += "+(1/" + i + ") ";
                suma += 1/i;
            }
            else{
                resultado += "-(1/" + i + ") ";
                suma -= 1/i;
            }
        }
        System.out.println("Sumatoria: " + resultado);
        System.out.println("Sumatoria: " + suma);
    }
}

/***
 * EVIDENCIA DEL RUN:
Sumatoria: -(1/1) +(1/2) -(1/3) +(1/4) -(1/5) +(1/6) -(1/7) +(1/8) -(1/9) +(1/10) 
Sumatoria: -1.0
BUILD SUCCESSFUL (total time: 0 seconds)

 */