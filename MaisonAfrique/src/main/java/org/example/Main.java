
package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Menu menu = new Menu();
        Receipt receipt = new Receipt();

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

                boolean ordering = true;

                while (ordering) {

                    System.out.println("\n===== NEW ORDER =====");
                    System.out.println("1. Add Food Item");
                    System.out.println("2. Add Drink");
                    System.out.println("3. Add Main Side");
                    System.out.println("4. View Order");
                    System.out.println("5. Checkout");
                    System.out.println("6. Cancel Order");
                    System.out.print("Select an option: ");

                    String orderChoice = scanner.nextLine();

                    if (orderChoice.equals("1")) {

                        System.out.println("\nAdd Food Item");

                        menu.displayFoodCategories();

                        System.out.print("\nSelect a food category: ");
                        String categoryChoice = scanner.nextLine();

                        if (categoryChoice.equals("1") ||
                                categoryChoice.equals("2") ||
                                categoryChoice.equals("3") ||
                                categoryChoice.equals("4")) {

                            int category =
                                    Integer.parseInt(categoryChoice);

                            menu.displayFoodItems(category);

                            System.out.print("\nSelect a meal: ");
                            String mealChoice = scanner.nextLine();

                            System.out.println(
                                    "You selected meal number " + mealChoice
                            );

                        } else {

                            System.out.println("Invalid food category.");
                        }

                    } else if (orderChoice.equals("2")) {

                        System.out.println("\nAdd Drink");
                        menu.displayDrinks();

                        System.out.println(
                                "Drink selection will be added in the next step."
                        );

                    } else if (orderChoice.equals("3")) {

                        System.out.println("\nAdd Main Side");
                        menu.displaySides();

                        System.out.println(
                                "Side selection will be added in the next step."
                        );

                    } else if (orderChoice.equals("4")) {

                        order.displayOrder();

                    } else if (orderChoice.equals("5")) {

                        if (order.isValid()) {

                            order.displayOrder();

                            System.out.print(
                                    "\nConfirm and save this order? (Y/N): "
                            );

                            String confirm = scanner.nextLine();

                            if (confirm.equalsIgnoreCase("Y")) {
                                receipt.saveReceipt(order);
                                ordering = false;
                            } else {
                                System.out.println("Checkout cancelled.");
                            }

                        } else {

                            System.out.println("\nYour order is empty.");

                            System.out.println(
                                    "Add food, a drink, or a main side before checkout."
                            );
                        }

                    } else if (orderChoice.equals("6")) {

                        order.cancelOrder();
                        ordering = false;

                    } else {

                        System.out.println(
                                "Invalid selection. Please try again."
                        );
                    }
                }

            } else if (choice.equals("0")) {

                System.out.println(
                        "\nThank you for visiting Maison D'Afrique!"
                );

                running = false;

            } else {

                System.out.println(
                        "Invalid selection. Please try again."
                );
            }
        }

        scanner.close();
    }
}