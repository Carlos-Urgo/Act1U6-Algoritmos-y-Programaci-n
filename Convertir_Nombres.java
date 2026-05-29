/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package convertir_nombres;

import java.util.Scanner;


public class Convertir_Nombres {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     Scanner entrada = new Scanner(System.in);

        while (true) {

            System.out.println("Ingrese el nombre completo en minusculas:");
            System.out.println("Escriba 'salir' para terminar.");

            String nombre = entrada.nextLine();

            if (nombre.equalsIgnoreCase("salir")) {
                System.out.println("Programa finalizado.");
                break;
            }

            String nombreMayusculas = nombre.toUpperCase();

            System.out.println("Nombre convertido:");
            System.out.println(nombreMayusculas);

            System.out.println();
        }
    }
}
