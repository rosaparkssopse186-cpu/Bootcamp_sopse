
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

    public void displayFoodItems(int category) {

        System.out.println("\n===== AVAILABLE MEALS =====");

        if (category == 1) {
            System.out.println("1. Fufu Corn & Njama Njama");
            System.out.println("2. Eru & Water Fufu");
            System.out.println("3. Ndole, Sweet Plantains & Fermented Cassava");

        } else if (category == 2) {
            System.out.println("1. Puff-Puff and Beans");
            System.out.println("2. Suya");
            System.out.println("3. Roasted Corn");

        } else if (category == 3) {
            System.out.println("1. Poisson Braisé (Grilled Fish)");
            System.out.println("2. Poulet Braisé (Grilled Chicken)");
            System.out.println("3. Grilled Meat");

        } else if (category == 4) {
            System.out.println("1. Pepper Soup");
            System.out.println("2. Tomato Stew");

        } else {
            System.out.println("Invalid food category.");
        }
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
        System.out.println("2. Fried Plantains - $4.00");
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

    public void displayCondiments() {
        System.out.println("\n===== SELECT YOUR CONDIMENTS =====");
        System.out.println("1. House Pepper Sauce");
        System.out.println("2. Hot Pepper Sauce");
        System.out.println("3. Mild Pepper Sauce");
        System.out.println("4. Garlic Sauce");
        System.out.println("5. Green Pepper Sauce");
        System.out.println("6. House Special Sauce");
        System.out.println("Enter 0 when finished or if you do not want any.");
    }

    public String findCondiment(String name) {

        String choice = name.trim().toLowerCase();

        if (choice.equals("house pepper sauce")
                || choice.equals("house pepper")
                || choice.equals("house sauce")
                || choice.equals("pepper")) {
            return "House Pepper Sauce";
        }

        if (choice.equals("hot pepper sauce")
                || choice.equals("hot pepper")
                || choice.equals("hot")) {
            return "Hot Pepper Sauce";
        }

        if (choice.equals("mild pepper sauce")
                || choice.equals("mild pepper")) {
            return "Mild Pepper Sauce";
        }

        if (choice.equals("garlic sauce")
                || choice.equals("garlic")) {
            return "Garlic Sauce";
        }

        if (choice.equals("green pepper sauce")
                || choice.equals("green pepper")) {
            return "Green Pepper Sauce";
        }

        if (choice.equals("house special sauce")
                || choice.equals("special sauce")
                || choice.equals("special")) {
            return "House Special Sauce";
        }

        return null;
    }

    public boolean isValidCondiment(String condiment) {
        return findCondiment(condiment) != null;
    }

    public void loadToppingsFromFile() {

        try {
            java.io.InputStream input =
                    getClass().getClassLoader()
                            .getResourceAsStream("toppings.txt");

            if (input == null) {
                System.out.println("Topping file not found.");
                return;
            }

            Scanner scanner = new Scanner(input);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();

                String[] parts = line.split("\\|");

                if (parts.length == 5) {
                    String name = parts[0].trim();

                    boolean isPremium =
                            Boolean.parseBoolean(parts[1].trim());

                    double smallPrice =
                            Double.parseDouble(parts[2].trim());

                    double mediumPrice =
                            Double.parseDouble(parts[3].trim());

                    double largePrice =
                            Double.parseDouble(parts[4].trim());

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

        String choice = normalizeName(name);

        for (Topping topping : toppings) {

            String menuName = normalizeName(topping.getName());

            if (menuName.equals(choice)) {
                return topping;
            }

            // Accept singular and plural names.
            if (menuName.equals(choice + "s")
                    || choice.equals(menuName + "s")) {
                return topping;
            }

            // Handle common plural endings such as berries.
            if (menuName.endsWith("ies")
                    && menuName.substring(0, menuName.length() - 3)
                    .concat("y").equals(choice)) {
                return topping;
            }

            if (choice.endsWith("ies")
                    && choice.substring(0, choice.length() - 3)
                    .concat("y").equals(menuName)) {
                return topping;
            }
        }

        return null;
    }

    private String normalizeName(String name) {

        return name.trim()
                .toLowerCase()
                .replaceAll("\\s+", " ");
    }
}