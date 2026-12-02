
package org.example;

import java.util.ArrayList;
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
            System.out.println("2. Finish Customer");
            System.out.println("3. Close Program");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                Order order = new Order();
                runOrder(scanner, menu, receipt, order);

            } else if (choice.equals("2")) {
                System.out.println("\nThank you for visiting Maison D'Afrique!");

            } else if (choice.equals("3")) {
                System.out.println("\nThank you for visiting Maison D'Afrique!");
                System.out.println("We hope to see you again soon.");
                running = false;

            } else {
                System.out.println("Invalid selection. Please try again.");
            }
        }

        scanner.close();
    }

    // ORDER MENU

    public static void runOrder(
            Scanner scanner, Menu menu, Receipt receipt, Order order) {

        boolean ordering = true;

        while (ordering) {
            System.out.println("\n===== NEW ORDER =====");
            System.out.println("1. Add Food Item");
            System.out.println("2. Add Drink");
            System.out.println("3. Add Main Side");
            System.out.println("4. View Order");
            System.out.println("5. Remove Item");
            System.out.println("6. Checkout");
            System.out.println("7. Cancel Order");
            System.out.println("8. Order Signature Item");
            System.out.println("9. Back to Main Menu");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                addFoodItem(scanner, menu, order);

            } else if (choice.equals("2")) {
                addDrink(scanner, menu, order);

            } else if (choice.equals("3")) {
                addSide(scanner, menu, order);

            } else if (choice.equals("4")) {
                order.displayOrder();

            } else if (choice.equals("5")) {
                removeItem(scanner, order);

            } else if (choice.equals("6")) {
                if (order.isValid()) {
                    order.displayOrder();

                    if (confirm(scanner, "Confirm and save this order?")) {
                        receipt.saveReceipt(order);
                        ordering = false;
                    }
                } else {
                    System.out.println("Your order is empty.");
                }

            } else if (choice.equals("7")) {
                if (confirm(scanner, "Are you sure you want to cancel this order?")) {
                    order.cancelOrder();
                    ordering = false;
                }

            } else if (choice.equals("8")) {
                addSignatureItem(scanner, menu, order);

            } else if (choice.equals("9")) {
                if (!order.isValid()) {
                    ordering = false;
                } else if (confirm(scanner, "Going back will cancel your order. Continue?")) {
                    order.cancelOrder();
                    ordering = false;
                }

            } else {
                System.out.println("Invalid selection. Please try again.");
            }
        }
    }

    // REUSABLE CONFIRMATION

    public static boolean confirm(Scanner scanner, String message) {

        while (true) {
            System.out.print("\n" + message + " (Y/N): ");
            String answer = scanner.nextLine().trim();

            if (answer.equalsIgnoreCase("Y")) return true;
            if (answer.equalsIgnoreCase("N")) return false;

            System.out.println("Please enter Y or N.");
        }
    }

    // REUSABLE SIZE SELECTION

    public static String selectSize(Scanner scanner, boolean drink) {

        while (true) {
            System.out.println("\n===== SELECT SIZE =====");

            if (drink) {
                System.out.println("1. Small - $2.00");
                System.out.println("2. Medium - $2.50");
                System.out.println("3. Large - $3.00");
            } else {
                System.out.println("1. Small - $10.00");
                System.out.println("2. Medium - $15.00");
                System.out.println("3. Large - $20.00");
            }

            System.out.println("0. Cancel");
            System.out.print("Select a size: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) return "Small";
            if (choice.equals("2")) return "Medium";
            if (choice.equals("3")) return "Large";
            if (choice.equals("0")) return "";

            System.out.println("Invalid size. Please try again.");
        }
    }

    public static int getSizeNumber(String size) {
        if (size.equals("Medium")) return 2;
        if (size.equals("Large")) return 3;
        return 1;
    }

    // ADD FOOD ITEM

    public static void addFoodItem(
            Scanner scanner, Menu menu, Order order) {

        System.out.println("\n===== ADD FOOD ITEM =====");

        menu.displayFoodCategories();
        System.out.println("0. Back to New Order Menu");
        System.out.print("Select a category: ");

        String choice = scanner.nextLine().trim();

        if (choice.equals("0")) return;

        int category;
        String categoryName;

        if (choice.equals("1")) {
            category = 1;
            categoryName = "Traditional Meals";
        } else if (choice.equals("2")) {
            category = 2;
            categoryName = "Street Food";
        } else if (choice.equals("3")) {
            category = 3;
            categoryName = "Grilled & Barbecue";
        } else if (choice.equals("4")) {
            category = 4;
            categoryName = "Soups & Stews";
        } else {
            System.out.println("Invalid category.");
            return;
        }

        String[] meals;

        if (category == 1) {
            meals = new String[]{
                    "Fufu Corn & Njama Njama",
                    "Eru & Water Fufu",
                    "Ndole, Sweet Plantains & Fermented Cassava"
            };
        } else if (category == 2) {
            meals = new String[]{
                    "Puff-Puff and Beans", "Suya", "Roasted Corn"
            };
        } else if (category == 3) {
            meals = new String[]{
                    "Poisson Braisé (Grilled Fish)",
                    "Poulet Braisé (Grilled Chicken)",
                    "Grilled Meat"
            };
        } else {
            meals = new String[]{"Pepper Soup", "Tomato Stew"};
        }

        menu.displayFoodItems(category);
        System.out.print("Select a meal: ");
        String mealChoice = scanner.nextLine().trim();

        int mealNumber;

        try {
            mealNumber = Integer.parseInt(mealChoice);
        } catch (NumberFormatException e) {
            System.out.println("Invalid meal selection.");
            return;
        }

        if (mealNumber < 1 || mealNumber > meals.length) {
            System.out.println("Invalid meal selection.");
            return;
        }

        String mealName = meals[mealNumber - 1];
        String size = selectSize(scanner, false);

        if (size.isEmpty()) return;

        FoodItem food = new FoodItem(mealName, categoryName, size);

        if (mealName.equals("Roasted Corn")
                && confirm(scanner, "Would you like African Pear?")) {
            food.setOptionalAccompaniment("African Pear");
        }

        customizeToppings(scanner, menu, food);
        customizeCondiments(scanner, menu, food);
        selectIncludedSides(scanner, food);

        System.out.print("\nEnter special instructions (or press Enter): ");
        food.setSpecialOption(scanner.nextLine().trim());

        order.addItem(food);

        System.out.println("\nFood added successfully!");
        food.displayDetails();
    }

    // TOPPING CUSTOMIZATION

    public static void customizeToppings(
            Scanner scanner, Menu menu, FoodItem food) {

        System.out.println("\n===== CUSTOMIZE YOUR MEAL =====");
        menu.displayToppings();

        System.out.println("Enter topping names separated by commas.");
        System.out.println("Enter 0 when finished.");

        while (true) {
            System.out.print("Select topping(s): ");
            String answer = scanner.nextLine().trim();

            if (answer.equals("0")) return;

            for (String name : answer.split(",")) {
                String toppingName = name.trim();

                if (toppingName.isEmpty()) continue;

                Topping topping = menu.findTopping(toppingName);

                if (topping == null) {
                    System.out.println(toppingName + " was not found.");
                } else if (hasTopping(food, topping.getName())) {
                    System.out.println(topping.getName() + " is already selected.");
                } else {
                    food.addTopping(topping);
                    System.out.println(topping.getName() + " added!");
                    System.out.printf("Additional cost: $%.2f%n",
                            topping.getPrice(getSizeNumber(food.getSize())));
                }
            }

            System.out.printf("Current total: $%.2f%n", food.calculatePrice());
        }
    }

    public static boolean hasTopping(FoodItem food, String name) {
        for (Topping topping : food.getSelectedToppings()) {
            if (topping.getName().equalsIgnoreCase(name)) return true;
        }
        return false;
    }

    // CONDIMENT CUSTOMIZATION

    public static void customizeCondiments(
            Scanner scanner, Menu menu, FoodItem food) {

        System.out.println("\n===== CONDIMENT CUSTOMIZATION =====");
        menu.displayCondiments();

        System.out.println("Enter condiment names separated by commas.");
        System.out.println("Enter 0 when finished.");

        ArrayList<String> selected = new ArrayList<>();

        while (true) {
            System.out.print("Select condiment(s): ");
            String answer = scanner.nextLine().trim();

            if (answer.equals("0")) break;

            for (String name : answer.split(",")) {
                String condiment = menu.findCondiment(name.trim());

                if (condiment == null) {
                    System.out.println(name.trim() + " is not available.");
                } else if (selected.contains(condiment)) {
                    System.out.println(condiment + " is already selected.");
                } else {
                    selected.add(condiment);
                    System.out.println(condiment + " added!");
                }
            }
        }

        food.setCondiments(String.join(", ", selected));
    }

    // INCLUDED SIDES

    public static void selectIncludedSides(
            Scanner scanner, FoodItem food) {

        System.out.println("\n===== INCLUDED SIDES =====");
        System.out.println("1. Boiled Plantains");
        System.out.println("2. Boiled Yams");
        System.out.println("3. Fermented Cassava");
        System.out.println("4. Water Fufu");
        System.out.println("0. Finish");

        while (true) {
            System.out.print("Select a side: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) return;

            String side = "";

            if (choice.equals("1")) side = "Boiled Plantains";
            else if (choice.equals("2")) side = "Boiled Yams";
            else if (choice.equals("3")) side = "Fermented Cassava";
            else if (choice.equals("4")) side = "Water Fufu";

            if (side.isEmpty()) {
                System.out.println("Invalid selection.");
            } else {
                food.addIncludedSide(side);
                System.out.println(side + " added!");
            }
        }
    }

    // SIGNATURE ITEMS

    public static void addSignatureItem(
            Scanner scanner, Menu menu, Order order) {

        System.out.println("\n===== MAISON D'AFRIQUE SIGNATURE ITEMS =====");
        System.out.println("1. Signature Fufu and Eru");
        System.out.println("2. Signature Poulet DG");
        System.out.println("3. Signature Rice and Tomato Stew with Chicken");
        System.out.println("0. Back");

        System.out.print("Select a Signature Item: ");
        String choice = scanner.nextLine().trim();

        if (choice.equals("0")) return;

        if (!choice.equals("1") && !choice.equals("2")
                && !choice.equals("3")) {
            System.out.println("Invalid Signature Item selection.");
            return;
        }

        String size = selectSize(scanner, false);
        if (size.isEmpty()) return;

        FoodItem food;

        if (choice.equals("1")) {
            food = new SignatureFufuEru(size);
        } else if (choice.equals("2")) {
            food = new SignaturePouletDG(size);
        } else {
            food = new SignatureRiceTomatoStew(size);
        }

        System.out.println("\n" + food.getName());
        System.out.println("Included Ingredients: "
                + food.getSignatureIngredients());

        customizeSignatureToppings(scanner, menu, food);

        System.out.print("Enter special instructions (or press Enter): ");
        food.setSpecialOption(scanner.nextLine().trim());

        order.addItem(food);

        System.out.println("\nSignature Item added successfully!");
        food.displayDetails();
    }

    // SIGNATURE TOPPINGS

    public static void customizeSignatureToppings(
            Scanner scanner, Menu menu, FoodItem food) {

        boolean customizing = true;

        while (customizing) {
            System.out.println("\n===== CUSTOMIZE SIGNATURE ITEM =====");
            System.out.println("1. Add Topping");
            System.out.println("2. Remove Topping");
            System.out.println("3. View Toppings");
            System.out.println("4. Finish");

            System.out.print("Select an option: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {

                menu.displayToppings();

                System.out.println("\nEnter one or more topping names separated by commas.");
                System.out.println("Capital letters do not matter.");
                System.out.println("Example: extra meat, ONIONS, Chicken");
                System.out.print("Enter topping name(s): ");

                String answer = scanner.nextLine();

                String[] toppingNames = answer.split(",");

                for (String name : toppingNames) {

                    String toppingName = name.trim();

                    if (toppingName.isEmpty()) {
                        continue;
                    }

                    Topping topping = menu.findTopping(toppingName);

                    if (topping == null) {
                        System.out.println(toppingName + " was not found.");
                    } else if (hasTopping(food, topping.getName())) {
                        System.out.println(topping.getName() + " is already selected.");
                    } else {
                        food.addTopping(topping);

                        int sizeNumber = getSizeNumber(food.getSize());
                        double price = topping.getPrice(sizeNumber);

                        System.out.println(topping.getName() + " added!");
                        System.out.printf("Additional cost: $%.2f%n", price);
                    }
                }

            } else if (choice.equals("2")) {

                if (food.getSelectedToppings().isEmpty()) {
                    System.out.println("No toppings to remove.");
                } else {
                    System.out.println("\n===== SELECTED TOPPINGS =====");

                    for (Topping topping : food.getSelectedToppings()) {
                        System.out.println("- " + topping.getName());
                    }

                    System.out.print("Enter topping name to remove: ");
                    String name = scanner.nextLine().trim();

                    Topping remove = null;

                    for (Topping topping : food.getSelectedToppings()) {
                        if (topping.getName().equalsIgnoreCase(name)) {
                            remove = topping;
                            break;
                        }
                    }

                    if (remove != null) {
                        food.removeTopping(remove);
                        System.out.println(remove.getName() + " removed!");
                    } else {
                        System.out.println("Topping not found in this order.");
                    }
                }

            } else if (choice.equals("3")) {

                if (food.getSelectedToppings().isEmpty()) {
                    System.out.println("No additional toppings selected.");
                } else {
                    System.out.println("\n===== SELECTED TOPPINGS =====");

                    for (Topping topping : food.getSelectedToppings()) {
                        System.out.println("- " + topping.getName());
                    }
                }

            } else if (choice.equals("4")) {
                customizing = false;

            } else {
                System.out.println("Invalid selection.");
            }

            if (customizing) {
                System.out.printf("Current total: $%.2f%n", food.calculatePrice());
            }
        }
    }

    // ADD DRINK

    public static void addDrink(
            Scanner scanner, Menu menu, Order order) {

        System.out.println("\n===== ADD DRINK =====");
        menu.displayDrinks();
        System.out.println("0. Back");
        System.out.print("Select a drink: ");

        String choice = scanner.nextLine().trim();

        if (choice.equals("0")) return;

        String[] drinks = {"Palm Wine", "Foléré", "Ginger Juice"};

        try {
            int number = Integer.parseInt(choice);

            if (number < 1 || number > drinks.length) {
                System.out.println("Invalid drink selection.");
                return;
            }

            String size = selectSize(scanner, true);
            if (size.isEmpty()) return;

            Drink drink = new Drink(drinks[number - 1], size);
            order.addItem(drink);

            System.out.println("Drink added successfully!");
            System.out.printf("Price: $%.2f%n", drink.calculatePrice());

        } catch (NumberFormatException e) {
            System.out.println("Invalid drink selection.");
        }
    }

    // ADD MAIN SIDE

    public static void addSide(
            Scanner scanner, Menu menu, Order order) {

        System.out.println("\n===== ADD MAIN SIDE =====");
        menu.displaySides();
        System.out.println("0. Back");
        System.out.print("Select a side: ");

        String choice = scanner.nextLine().trim();

        if (choice.equals("0")) return;

        String sideName = "";

        if (choice.equals("1")) sideName = "White Rice";
        else if (choice.equals("2")) sideName = "Fried Plantains";

        if (sideName.isEmpty()) {
            System.out.println("Invalid side selection.");
            return;
        }

        Side side = new Side(sideName);
        order.addItem(side);

        System.out.println("Main side added successfully!");
        System.out.printf("Price: $%.2f%n", side.calculatePrice());
    }

    // REMOVE ITEM

    public static void removeItem(
            Scanner scanner, Order order) {

        ArrayList<MenuItem> items = order.getItems();

        if (items.isEmpty()) {
            System.out.println("There are no items to remove.");
            return;
        }

        order.displayOrder();

        System.out.print("Enter item number to remove (0 to cancel): ");
        String choice = scanner.nextLine().trim();

        try {
            int number = Integer.parseInt(choice);

            if (number == 0) return;

            if (number >= 1 && number <= items.size()) {
                order.removeItem(number - 1);
                System.out.println("Item removed successfully!");
            } else {
                System.out.println("Invalid item number.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
        }
    }
}