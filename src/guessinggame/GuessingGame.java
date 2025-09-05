/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package guessinggame;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class GuessingGame {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int guessNum = 7;
        
        System.out.println("Guess a number from 1 to 10");
        int userNum = sc.nextInt();
        
        while (true) {
            if (guessNum != userNum) {
                System.out.println("Try again!");
                
                System.out.println("Guess a number from 1 to 10");
                userNum = sc.nextInt();
            }else {
                System.out.println("Congratulations! You guessed it!");
                break;
            }
        }
    }
    
}
