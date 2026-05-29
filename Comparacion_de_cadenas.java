/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package comparacion_de_cadenas;

import java.util.Scanner;

public class Comparacion_de_cadenas {

    
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);

        String opcion = "si";

        while (opcion.equalsIgnoreCase("si")) {

            System.out.println("Ingrese la primera cadena:");
            String cadena1 = entrada.nextLine();

            System.out.println("Ingrese la segunda cadena:");
            String cadena2 = entrada.nextLine();

            if (cadena1.length() == cadena2.length()) {
                System.out.println("Las cadenas tienen la misma longitud.");
            } else {
                System.out.println("Las cadenas tienen diferente longitud.");
            }

            if (cadena1.equals(cadena2)) {
                System.out.println("El contenido de las cadenas es igual.");
            } else {
                System.out.println("El contenido de las cadenas es diferente.");
            }

            System.out.println("\nDesea comparar otras cadenas? (si/no)");
            opcion = entrada.nextLine();

            System.out.println();
        }

        System.out.println("Programa finalizado.");
    }
}
