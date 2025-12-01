/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;


import java.util.Scanner;

/**
 * Clase principal para interactuar con el usuario.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        IBANValidator validator = new IBANValidator();

        System.out.println("Validador de IBAN");

        while (true) {
            System.out.print("\nIntroduce un IBAN (ej: ES9121000418450200051332) o 'salir': ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("salir")) {
                break;
            }

            if (input.isEmpty()) {
                continue;
            }

            if (validator.isValidIBAN(input)) {
                System.out.println("¡El IBAN es válido!");
            } else {
                System.out.println("El IBAN no es válido.");
            }
        }

        System.out.println("¡Gracias por usar el validador!");
        scanner.close();
    }
}

