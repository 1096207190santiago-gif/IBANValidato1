/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

import java.util.Scanner;
/**
 * Clase principal del programa que gestiona la interacción con el usuario.
 * 
 * Permite introducir IBANs uno tras otro y validarlos usando la clase {@link IBANValidator}.
 * El programa continúa hasta que el usuario decide salir.
 * 
 */
public class Main {

    /**
     * Punto de entrada del programa.
     * 
     * Inicia un bucle interactivo para validar IBANs.
     * 
     *
     * @param args argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        IBANValidator validator = new IBANValidator();
        String respuesta;

        do {
            System.out.print("Introduce un número IBAN para validar: ");
            String iban = scanner.nextLine().trim();

            try {
                if (validator.isValidIBAN(iban)) {
                    System.out.println("El IBAN es válido.");
                } else {
                    System.out.println("El IBAN no es válido.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("️ Error: " + e.getMessage());
            }

            System.out.print("¿Deseas validar otro IBAN? (s/n): ");
            respuesta = scanner.nextLine().trim().toLowerCase();

        } while (respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí"));

        System.out.println(" ¡Gracias por usar el validador de IBAN!");
        scanner.close();
    }
}



