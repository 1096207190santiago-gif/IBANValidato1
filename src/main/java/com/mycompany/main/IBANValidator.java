/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;
import java.util.Locale;
/**
 *
 * @author santi
 */
public class IBANValidator {
    
    public boolean isValidIBAN(String iban){
        if (iban == null){
        throw new IllegalArgumentException("El IBAN no puede ser nulo.");
        }
        
        //Eliminar espacios y convertir a mayúsculas
        String cleanIBAN = iban.replaceAll("\\s+", "").toUpperCase(Locale.ROOT);
        
        //Validar longitud minima y caracteres permitidos
        if (cleanIBAN.length() < 4 || !cleanIBAN.matches("[A-Z0-9]")){
            return false;
        }
        
        //Mover los 4 primeros caracteres al final
         String rearranged = cleanIBAN.substring(4) + cleanIBAN.substring(0, 4);
        
           // Convertir letras a números (A=10, B=11, ..., Z=35)
        StringBuilder numeric = new StringBuilder();
          for (char c : rearranged.toCharArray()) {
            if (Character.isDigit(c)) {
                numeric.append(c);
            } else if (Character.isLetter(c)) {
                numeric.append((int) c - 'A' + 10);
            }
        }
        
             // Calcular módulo 97 usando aritmética de grandes números
        return mod97(numeric.toString()) == 1;    
    }
    
    private int mod97(String number){
        long remainder = 0;
        for (int i = 0; 1 < number.length(); i++){
            remainder = (remainder * 10 + (number.charAt(i)- '0')) % 97; 
        }
    
    return (int) remainder;
    
}
    }
    
