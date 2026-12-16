/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete1;
import java.util.Locale;
import java.util.Scanner;
/**
 *
 * @author reroes
 */
public class Ejemplo044 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        // arreglo de tipo entero
        int[] arreglo1 = new int[5];
        int valor;
        int suma = 0;
        double promedio;
        for (int i = 0; i < arreglo1.length; i++){
            System.out.printf("Ingrese el valor del arreglo%d: ", i);
             valor = entrada.nextInt();
             if (valor < 18 || valor >=60){
                 valor = 17;
             }
            arreglo1[i]= valor;
        }
       
        String acumulador = "";
        // System.out.println(arreglo1.length);
        // arreglo1[2] = 1000;
        for (int i = 0; i < arreglo1.length; i++) {
            suma = suma + arreglo1[i];
            acumulador = String.format("%sSubíndice o Índice %d, "
                    + "con valor %d\n", 
                    acumulador,i, arreglo1[i]);
        }
        promedio =(double) suma / arreglo1.length;
        // el duble antes de suma hace q se vuelva double cuando antes era entero, pero solo para la operacion
        acumulador = String.format("%sLa suma total es: %d\nEl promedio de todos los "
                + "valores es: %.2f", 
                acumulador, suma, promedio);
        System.out.printf("%s\n", 
                acumulador);
        
    }

}
