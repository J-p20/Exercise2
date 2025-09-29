/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vu.hexadecimaltrial;

/**
 *
 * @author lenovo
 */
import java.util.Scanner;
public class HexadecimalTrial {

    public static void main(String[] args) {
        Scanner mos= new Scanner(System.in);
        
        System.out.print("Enter a single hexadecimal digit (1-9) or (A-F)");
        String hexInput= mos.nextLine().toUpperCase();
        
        if (hexInput.length() != 1 || !hexInput.matches("[0-9A-F]")) {
            System.out.println("Invalid input. Please enter a single hexadecimal digit (0-9 or A-F).");
            return;
        }
        
        char hexChar = hexInput.charAt(0);
        int decimalValue;

        if (hexChar >= '0' && hexChar <= '9') {
            decimalValue = hexChar - '0';  
        } else {
            decimalValue = 10 + (hexChar - 'A');  
        }
        System.out.println("Decimal value: " + decimalValue );
    }
}
