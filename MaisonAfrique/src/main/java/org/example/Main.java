
package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Menu menu = new Menu();

        System.out.println("==================================");
        System.out.println("       MAISON D'AFRIQUE");
        System.out.println("       A Taste of Cameroon");
        System.out.println("==================================");

        boolean running = true;

        while (running) {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. New Order");
            System.out.println("0. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {

                Order order = new Order();

                System.out.println("\nNew order started!");
                menu.displayFoodCategories();
                menu.displayDrinks();
                menu.displaySides();
                menu.displayToppings();

            } else if (choice.equals("0")) {

                System.out.println("\nThank you for visiting Maison D'Afrique!");
                running = false;

            } else {

                System.out.println("Invalid selection. Please try again.");
            }
        }

        scanner.close();
    }
}