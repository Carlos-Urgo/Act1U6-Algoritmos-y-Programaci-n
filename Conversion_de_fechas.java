/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conversion_de_fechas;
import java.time.LocalDate;
import java.util.Scanner;

public class Conversion_de_fechas {

   
    public static void main(String[] args) {
    
        Scanner entrada = new Scanner(System.in);

        while (true) {

            System.out.println("Ingrese una fecha en formato YYYY-MM-DD");
            System.out.println("Escriba 'salir' para terminar:");

            String texto = entrada.nextLine();

            if (texto.equalsIgnoreCase("salir")) {
                System.out.println("Programa finalizado.");
                break;
            }

            LocalDate fecha = LocalDate.parse(texto);

            LocalDate semanaDespues = fecha.plusWeeks(1);
            LocalDate mesAntes = fecha.minusMonths(1);

            System.out.println("Fecha ingresada: " + fecha);
            System.out.println("Una semana despues: " + semanaDespues);
            System.out.println("Un mes antes: " + mesAntes);

            System.out.println();
        }
    }
}
