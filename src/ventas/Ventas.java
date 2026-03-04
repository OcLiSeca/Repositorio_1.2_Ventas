/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ventas;

import java.util.Scanner;

/**
 *
 * @author pc
 */
public class Ventas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    String empleado, cargo;
    Double ingreso, gasto, amensual, aanual;
        Scanner lectura = new Scanner(System .in);
       
        //Entrada de datos
        System.out.print("Ingrese nombre del emplado: ");
        empleado=lectura.next();
        System.out.print("Ingrese cargo del emplado: ");
        cargo=lectura.next();
        System.out.print("Ingrese pago mensual:");
        ingreso=lectura.nextDouble();
        System.out.print("Ingrese gasto mensual:");
        gasto=lectura.nextDouble();
           
        amensual = ingreso - gasto;
        aanual = amensual * 12;
        
        System.out.println("El nombre del empleado es: " + empleado );
        System.out.println("El cargo es: " + cargo );
        System.out.println("El ahorro mensual es: " + amensual );
        System.out.println("El ahorra anual es: " + aanual );
    }
}
