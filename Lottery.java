/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vu.lottery;

/**
 *
 * @author lenovo
 */
import java.util.Scanner;
public class Lottery {

    public static void main(String[] args) {
        
        String lottery = String.format("%03d", (int)(Math.random() * 1000));

        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter your lottery pick (three digits): ");
        String guess = input.nextLine();

        if (!guess.matches("\\d{3}")) {
            System.out.println("Invalid input. Please enter exactly 3 digits.");
            return;
        }

        System.out.println("The lottery number is: " + lottery);

        if (guess.equals(lottery)) {
            System.out.println("Exact match: you win $10,000");
        }
       
        else if (containsAllDigits(guess, lottery)) {
            System.out.println("All digits match (but not in order): you win $3,000");
        }
        
        else if (hasAnyMatchingDigit(guess, lottery)) {
            System.out.println("One digit matches: you win $1,000");
        } else {
            System.out.println("Sorry, no match.");
        }
    }

    private static boolean containsAllDigits(String guess, String lottery) {
        char[] guessChars = guess.toCharArray();
        char[] lotteryChars = lottery.toCharArray();

        for (char c : guessChars) {
            if (!lottery.contains(String.valueOf(c))) {
                return false;
            }
        }
        
        return !guess.equals(lottery);
    }

    private static boolean hasAnyMatchingDigit(String guess, String lottery) {
        for (int i = 0; i < guess.length(); i++) {
            if (lottery.contains(String.valueOf(guess.charAt(i)))) {
                return true;
            }
        }
        return false;
    }
}
