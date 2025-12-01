/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

import java.util.Scanner;
/**
 *
 * @author santi
 */
public class Main {

    
public static void main(String[] args){
Scanner scanner = new Scanner(System.in);
IBANValidator validator = new IBANValidator();
String continuar;

do{
    System.out.println("introduce un número IBAN para validar");
    String iban = scanner.nextLine().trim();
    
    try {
        if (validator.isValidIBAN(iban)){
            System.out.println("El IBAN es válido");
        } else{
            System.out.println("El IBAN no es válido");
        }
    } catch (IllegalArumentException e){
        System.out.print("ERROR: " + e.getMessage());
    }
       System.out,println("¿Deseas validar otro IBAN? (s/n)");
       continuar = scanner.nextLine().trim().toLowerCase();
        
    } while (continuar.equals("s") || continuar.equals("si") || continuar.equals("si"));
    }
}





