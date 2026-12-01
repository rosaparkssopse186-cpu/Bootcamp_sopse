package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

    private ArrayList<Topping> toppings;

    public Menu() {
        toppings = new ArrayList<>();
        loadToppingsFromFile();
    }

    public void displayFoodCategories() {
        System.out.println("\n===== FOOD CATEGORIES =====");
        System.out.println("1. Traditional Meals");
        System.out.println("2. Street Food");
        System.out.println("3. Grilled & Barbecue");
        System.out.println("4. Soups & Stews");
    }

    public void displayDrinks() {
        System.out.println("\n===== DRINKS =====");
        System.out.println("1. Palm Wine");
        System.out.println("2. Foléré");
        System.out.println("3. Ginger Juice");
        System.out.println("Small: $2.00 | Medium: $2.50 | Large: $3.00");
    }

    public void displaySides() {
        System.out.println("\n===== MAIN SIDES =====");
        System.out.println("1. White Rice - $5.00");
        System.out.println("2. Puff-Puff - $3.00");
    }

    public void displayToppings() {
        System.out.println("\n===== TOPPINGS =====");

        for (Topping topping : toppings) {
            System.out.println(topping.getName());

            if (topping.isPremium()) {
                System.out.println("Premium topping");
            } else {
                System.out.println("Regular topping - Free");
            }
        }
    }

    public void loadToppingsFromFile() {

        try {
            java.io.InputStream input =
                    getClass().getClassLoader()
                            .getResourceAsStream("src/main/resources/toppings.txt");

            if (input == null) {
                System.out.println("Topping file not found.");
                return;
            }

            Scanner scanner = new Scanner(input);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                String[] parts = line.split("\\|");

                if (parts.length == 5) {
                    String name = parts[0];

                    boolean isPremium =
                            Boolean.parseBoolean(parts[1]);

                    double smallPrice =
                            Double.parseDouble(parts[2]);

                    double mediumPrice =
                            Double.parseDouble(parts[3]);

                    double largePrice =
                            Double.parseDouble(parts[4]);

                    Topping topping = new Topping(
                            name,
                            isPremium,
                            smallPrice,
                            mediumPrice,
                            largePrice
                    );

                    toppings.add(topping);
                }
            }

            scanner.close();

            System.out.println("Toppings loaded: " + toppings.size());

        } catch (Exception e) {
            System.out.println("Error loading toppings: " + e.getMessage());
        }
    }

    public Topping findTopping(String name) {

        for (Topping topping : toppings) {
            if (topping.getName().equalsIgnoreCase(name)) {
                return topping;
            }
        }

        return null;
    }
}