/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package manipulacion_de_texto;

import java.util.Scanner;

public class Manipulacion_de_texto {

   
    public static void main(String[] args) {
        
          Scanner entrada = new Scanner(System.in);

        String texto;

        do {

            System.out.println("Ingrese un texto largo:");
            System.out.println("Escriba 'salir' para terminar.");

            texto = entrada.nextLine();

            if (texto.equalsIgnoreCase("salir")) {
                break;
            }

            texto = texto.toLowerCase();

            int contador = 0;

            String palabras[] = texto.split(" ");

            for (int i = 0; i < palabras.length; i++) {

                if (palabras[i].equals("ingeniería")) {
                    contador++;
                }
            }

            System.out.println("La palabra 'ingeniería' aparece "
                    + contador + " veces.");

            System.out.println();

        } while (true);

        System.out.println("Programa finalizado.");
    }
}
