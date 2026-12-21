// Club Penguin 🐧
// Codédex

import java.util.Scanner;

public class Main {
  public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);
    
    double exchangeRate = 0.0045;

    System.out.println("Welcome to Club Penguin! 🐧");
    System.out.println();
    
    System.out.print("How many coins do you have? ");
    int coins = scanner.nextInt(); 

    double dollars = coins * exchangeRate;
        
    System.out.print("You have: $");
    System.out.println(dollars);
  }
}
