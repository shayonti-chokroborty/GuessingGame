
package main;

import java.util.Scanner;

class Game {
    int secretNumber;

    Game(int number) {
        secretNumber = number;
    }
}

 public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        
     Game game = new Game(2); 
     System.out.println("Guess the number");
     try {
            int guess = sc.nextInt();
            if (guess == game.secretNumber) {
                System.out.println("You won!");
            } else {
                System.out.println("Try next time.");
            }

        }
     catch (Exception e) {
            System.out.println(" enter a number!");
        }

        sc.close();
    }
}