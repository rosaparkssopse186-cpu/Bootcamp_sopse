
package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Cameroon colors
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String YELLOW = "\u001B[33m";
    private static final String WHITE = "\u001B[97m";
    private static final String RESET = "\u001B[0m";
    private static final String BOLD = "\u001B[1m";

    private static final String GREEN_BG = "\u001B[42m";
    private static final String RED_BG = "\u001B[41m";
    private static final String YELLOW_BG = "\u001B[43m";

    // Topping list
    private static final String[] TOPPINGS = {
            "Beef", "Chicken", "Goat Meat", "Smoked Fish",
            "Fresh Fish", "Shrimp", "Extra Meat", "Boiled Egg",
            "Avocado", "Extra Plantains", "Mushrooms", "Extra Sauce",
            "Spinach", "Carrots", "Green Beans", "Cabbage",
            "Onions", "Tomatoes", "Bell Peppers", "Plantains",
            "African Seasoning"
    };

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Menu menu = new Menu();
        Receipt receipt = new Receipt();

        // Welcome screen
        System.out.println();
        System.out.println(GREEN_BG + "                      "
                + RED_BG + "                      "
                + YELLOW_BG + "                      " + RESET);

        System.out.println(GREEN_BG + "                      "
                + RED_BG + YELLOW + "          ★           "
                + "\u001B[39m" + YELLOW_BG + "                     " + RESET);

        System.out.println(GREEN_BG + "                      "
                + RED_BG + "                      "
                + YELLOW_BG + "                      " + RESET);

        System.out.println();
        System.out.println(WHITE + BOLD + "              MAISON D'AFRIQUE" + RESET);
        System.out.println(WHITE + BOLD + "             A TASTE OF CAMEROON" + RESET);
        System.out.println();
        System.out.println(YELLOW + BOLD + "          WELCOME TO OUR RESTAURANT" + RESET);

        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println(GREEN + BOLD + "MAIN MENU" + RESET);
            System.out.println(WHITE + "1. Start a New Order" + RESET);
            System.out.println(WHITE + "2. Finish Customer" + RESET);
            System.out.println(WHITE + "3. Close Program" + RESET);
            System.out.print(YELLOW + "Select an option: " + RESET);

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                runOrder(scanner, menu, receipt, new Order());
            } else if (choice.equals("2")) {
                System.out.println(GREEN + "Thank you for visiting Maison D'Afrique!" + RESET);
            } else if (choice.equals("3")) {
                System.out.println(GREEN + "Thank you for visiting Maison D'Afrique!" + RESET);
                System.out.println(YELLOW + "We hope to see you again soon." + RESET);
                running = false;
            } else {
                System.out.println(RED + "Invalid selection. Please try again." + RESET);
            }
        }

        scanner.close();
    }

    // ORDER MENU

    public static void runOrder(
            Scanner scanner, Menu menu, Receipt receipt, Order order) {

        boolean ordering = true;

        while (ordering) {
            System.out.println();
            System.out.println(GREEN + BOLD + "============= NEW ORDER =============" + RESET);
            System.out.println(WHITE + "1. Add Food Item" + RESET);
            System.out.println(WHITE + "2. Add Drink" + RESET);
            System.out.println(WHITE + "3. Add Main Side" + RESET);
            System.out.println(WHITE + "4. View Order" + RESET);
            System.out.println(WHITE + "5. Remove Item" + RESET);
            System.out.println(WHITE + "6. Checkout" + RESET);
            System.out.println(WHITE + "7. Cancel Order" + RESET);
            System.out.println(YELLOW + "8. Order Signature Item" + RESET);
            System.out.println(WHITE + "9. Back to Main Menu" + RESET);
            System.out.print(YELLOW + "Select an option: " + RESET);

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
                    System.out.println(RED + "Your order is empty." + RESET);
                }
            } else if (choice.equals("7")) {
                if (confirm(scanner, "Are you sure you want to cancel this order?")) {
                    order.cancelOrder();
                    ordering = false;
                }
            } else if (choice.equals("8")) {
                addSignatureItem(scanner, menu, order);
            } else if (choice.equals("9")) {
                if (!order.isValid()
                        || confirm(scanner, "Going back will cancel your order. Continue?")) {
                    if (order.isValid()) order.cancelOrder();
                    ordering = false;
                }
            } else {
                System.out.println(RED + "Invalid selection." + RESET);
            }
        }
    }

    // CONFIRMATION

    public static boolean confirm(Scanner scanner, String message) {
        while (true) {
            System.out.print(YELLOW + "\n" + message + " (Y/N): " + RESET);
            String answer = scanner.nextLine().trim();

            if (answer.equalsIgnoreCase("Y")) return true;
            if (answer.equalsIgnoreCase("N")) return false;

            System.out.println(RED + "Please enter Y or N." + RESET);
        }
    }

    // SIZE SELECTION

    public static String selectSize(Scanner scanner, boolean drink) {
        while (true) {
            System.out.println(GREEN + BOLD + "\n============= SELECT SIZE =============" + RESET);

            if (drink) {
                System.out.println("1. Small - $2.00");
                System.out.println("2. Medium - $2.50");
                System.out.println("3. Large - $3.00");
            } else {
                System.out.println("1. Small - $10.00");
                System.out.println("2. Medium - $15.00");
                System.out.println("3. Large - $20.00");
            }

            System.out.println(RED + "0. Cancel" + RESET);
            System.out.print(YELLOW + "Select a size: " + RESET);

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) return "Small";
            if (choice.equals("2")) return "Medium";
            if (choice.equals("3")) return "Large";
            if (choice.equals("0")) return "";

            System.out.println(RED + "Invalid size." + RESET);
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

        System.out.println(GREEN + "\n============= ADD FOOD ITEM =============" + RESET);
        menu.displayFoodCategories();
        System.out.println(RED + "0. Back" + RESET);
        System.out.print(YELLOW + "Select a category: " + RESET);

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
            System.out.println(RED + "Invalid category." + RESET);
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
            meals = new String[]{"Puff-Puff and Beans", "Suya", "Roasted Corn"};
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
        System.out.print(YELLOW + "Select a meal: " + RESET);

        try {
            int number = Integer.parseInt(scanner.nextLine().trim());

            if (number < 1 || number > meals.length) {
                System.out.println(RED + "Invalid meal selection." + RESET);
                return;
            }

            String mealName = meals[number - 1];
            String size = selectSize(scanner, false);
            if (size.isEmpty()) return;

            FoodItem food = new FoodItem(mealName, categoryName, size);

            if (mealName.equals("Roasted Corn")
                    && confirm(scanner, "Would you like African Pear?")) {
                food.setOptionalAccompaniment("African Pear");
            }

            customizeToppings(scanner, menu, food);
            customizeCondiments(scanner, menu, food);
            selectIncludedSides(scanner, food, mealName);

            System.out.print(YELLOW + "Special instructions (or press Enter): " + RESET);
            food.setSpecialOption(scanner.nextLine().trim());

            order.addItem(food);
            System.out.println(GREEN + "Food added successfully!" + RESET);
            food.displayDetails();

        } catch (NumberFormatException e) {
            System.out.println(RED + "Invalid meal selection." + RESET);
        }
    }

    // DISPLAY NUMBERED TOPPINGS

    public static void displayNumberedToppings() {
        System.out.println(GREEN + "\n========== PREMIUM TOPPINGS ==========" + RESET);

        for (int i = 0; i < 12; i++) {
            System.out.println(WHITE + (i + 1) + ". " + TOPPINGS[i] + RESET);
        }

        System.out.println(GREEN + "\n========== REGULAR TOPPINGS - FREE ==========" + RESET);

        for (int i = 12; i < TOPPINGS.length; i++) {
            System.out.println(WHITE + (i + 1) + ". " + TOPPINGS[i] + RESET);
        }
    }

    // ADD TOPPINGS BY NUMBER

    public static void selectToppings(
            Scanner scanner, Menu menu, FoodItem food) {

        displayNumberedToppings();

        System.out.println(WHITE + "\nEnter topping numbers separated by commas." + RESET);
        System.out.println(YELLOW + "Example: 1, 9, 17" + RESET);
        System.out.println(RED + "0. Finish" + RESET);
        System.out.print(YELLOW + "Select topping(s): " + RESET);

        String answer = scanner.nextLine().trim();
        if (answer.equals("0")) return;

        for (String choice : answer.split(",")) {
            try {
                int number = Integer.parseInt(choice.trim());

                if (number < 1 || number > TOPPINGS.length) {
                    System.out.println(RED + "Invalid topping number: " + number + RESET);
                    continue;
                }

                String name = TOPPINGS[number - 1];
                Topping topping = menu.findTopping(name);

                if (topping == null) {
                    System.out.println(RED + name + " is not available." + RESET);
                } else if (hasTopping(food, name)) {
                    System.out.println(YELLOW + name + " is already selected." + RESET);
                } else {
                    food.addTopping(topping);
                    double price = topping.getPrice(getSizeNumber(food.getSize()));

                    System.out.println(GREEN + name + " added!" + RESET);
                    System.out.printf(YELLOW + "Additional cost: $%.2f%n" + RESET, price);
                }

            } catch (NumberFormatException e) {
                System.out.println(RED + "Please enter topping numbers only." + RESET);
            }
        }

        System.out.printf(GREEN + "Current total: $%.2f%n" + RESET, food.calculatePrice());
    }

    // REGULAR FOOD TOPPINGS

    public static void customizeToppings(
            Scanner scanner, Menu menu, FoodItem food) {

        boolean adding = true;

        while (adding) {
            System.out.println(GREEN + "\n============= CUSTOMIZE YOUR MEAL =============" + RESET);
            selectToppings(scanner, menu, food);

            System.out.println(WHITE + "\n1. Add More Toppings" + RESET);
            System.out.println(WHITE + "2. Finish" + RESET);
            System.out.print(YELLOW + "Select an option: " + RESET);

            String choice = scanner.nextLine().trim();

            if (choice.equals("2")) {
                adding = false;
            } else if (!choice.equals("1")) {
                System.out.println(RED + "Invalid selection." + RESET);
            }
        }
    }

    // CHECK FOR DUPLICATE TOPPINGS

    public static boolean hasTopping(FoodItem food, String name) {
        for (Topping topping : food.getSelectedToppings()) {
            if (topping.getName().equalsIgnoreCase(name)) return true;
        }
        return false;
    }

    // REMOVE SIGNATURE TOPPING

    public static void removeSignatureTopping(
            Scanner scanner, FoodItem food) {

        ArrayList<Topping> selected = food.getSelectedToppings();

        if (selected.isEmpty()) {
            System.out.println(YELLOW + "No toppings to remove." + RESET);
            return;
        }

        System.out.println(GREEN + "\n========== SELECTED TOPPINGS ==========" + RESET);

        for (int i = 0; i < selected.size(); i++) {
            System.out.println(WHITE + (i + 1) + ". "
                    + selected.get(i).getName() + RESET);
        }

        System.out.println(RED + "0. Cancel" + RESET);
        System.out.print(YELLOW + "Select topping to remove: " + RESET);

        try {
            int number = Integer.parseInt(scanner.nextLine().trim());

            if (number == 0) return;

            if (number >= 1 && number <= selected.size()) {
                Topping removed = selected.get(number - 1);
                food.removeTopping(removed);
                System.out.println(GREEN + removed.getName() + " removed!" + RESET);
            } else {
                System.out.println(RED + "Invalid selection." + RESET);
            }

        } catch (NumberFormatException e) {
            System.out.println(RED + "Please enter a valid number." + RESET);
        }
    }

    // CONDIMENT CUSTOMIZATION

    public static void customizeCondiments(
            Scanner scanner, Menu menu, FoodItem food) {

        String[] condiments = {
                "House Pepper Sauce",
                "Hot Pepper Sauce",
                "Mild Pepper Sauce",
                "Garlic Sauce",
                "Green Pepper Sauce",
                "House Special Sauce"
        };

        ArrayList<String> selected = new ArrayList<>();

        System.out.println(GREEN
                + "\n============= CONDIMENT CUSTOMIZATION ============="
                + RESET);

        for (int i = 0; i < condiments.length; i++) {
            System.out.println(WHITE + (i + 1) + ". "
                    + condiments[i] + RESET);
        }

        System.out.println(RED + "0. Finish" + RESET);
        System.out.println(YELLOW
                + "Enter numbers separated by commas (Example: 1, 5)."
                + RESET);

        while (true) {
            System.out.print(YELLOW + "Select condiment(s): " + RESET);
            String answer = scanner.nextLine().trim();

            if (answer.equals("0")) break;

            for (String choice : answer.split(",")) {
                try {
                    int number = Integer.parseInt(choice.trim());

                    if (number < 1 || number > condiments.length) {
                        System.out.println(RED + "Invalid condiment number." + RESET);
                        continue;
                    }

                    String condiment = condiments[number - 1];

                    if (selected.contains(condiment)) {
                        System.out.println(YELLOW
                                + condiment + " is already selected."
                                + RESET);
                    } else {
                        selected.add(condiment);
                        System.out.println(GREEN
                                + condiment + " added!"
                                + RESET);
                    }

                } catch (NumberFormatException e) {
                    System.out.println(RED
                            + "Please enter condiment numbers only."
                            + RESET);
                }
            }
        }

        food.setCondiments(String.join(", ", selected));
    }

    // INCLUDED SIDES

    public static void selectIncludedSides(
            Scanner scanner, FoodItem food, String mealName) {

        System.out.println(GREEN + "\n============= INCLUDED SIDES =============" + RESET);
        System.out.println("1. Boiled Plantains");
        System.out.println("2. Boiled Yams");
        System.out.println("3. Fermented Cassava");
        System.out.println("4. Water Fufu");

        if (mealName.equalsIgnoreCase("Fufu Corn & Njama Njama")) {
            System.out.println(YELLOW + "5. Fufu Corn" + RESET);
        }

        System.out.println(RED + "0. Finish" + RESET);

        while (true) {
            System.out.print(YELLOW + "Select a side: " + RESET);
            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) return;

            String[] sides = {
                    "Boiled Plantains", "Boiled Yams",
                    "Fermented Cassava", "Water Fufu", "Fufu Corn"
            };

            try {
                int number = Integer.parseInt(choice);

                if (number < 1 || number > 4
                        && !(number == 5 && mealName.equalsIgnoreCase(
                        "Fufu Corn & Njama Njama"))) {
                    System.out.println(RED + "Invalid selection." + RESET);
                } else {
                    food.addIncludedSide(sides[number - 1]);
                    System.out.println(GREEN + sides[number - 1] + " added!" + RESET);
                }

            } catch (NumberFormatException e) {
                System.out.println(RED + "Please enter a valid number." + RESET);
            }
        }
    }

    // SIGNATURE ITEMS

    public static void addSignatureItem(
            Scanner scanner, Menu menu, Order order) {

        System.out.println(GREEN + BOLD
                + "\n========== MAISON D'AFRIQUE SIGNATURE ITEMS ==========" + RESET);

        System.out.println(YELLOW + "1. Signature Fufu and Eru" + RESET);
        System.out.println(YELLOW + "2. Signature Poulet DG" + RESET);
        System.out.println(YELLOW + "3. Signature Rice and Tomato Stew with Chicken" + RESET);
        System.out.println(RED + "0. Back" + RESET);
        System.out.print(YELLOW + "Select a Signature Item: " + RESET);

        String choice = scanner.nextLine().trim();

        if (choice.equals("0")) return;

        if (!choice.equals("1") && !choice.equals("2") && !choice.equals("3")) {
            System.out.println(RED + "Invalid Signature Item selection." + RESET);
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

        System.out.println(YELLOW + "\n" + food.getName() + RESET);
        System.out.println(WHITE + "Included Ingredients: "
                + food.getSignatureIngredients() + RESET);

        customizeSignatureToppings(scanner, menu, food);

        System.out.print(YELLOW + "Special instructions (or press Enter): " + RESET);
        food.setSpecialOption(scanner.nextLine().trim());

        order.addItem(food);
        System.out.println(GREEN + "Signature Item added successfully!" + RESET);
        food.displayDetails();
    }

    // SIGNATURE TOPPING CUSTOMIZATION

    public static void customizeSignatureToppings(
            Scanner scanner, Menu menu, FoodItem food) {

        boolean customizing = true;

        while (customizing) {
            System.out.println(GREEN + BOLD
                    + "\n========== CUSTOMIZE SIGNATURE ITEM ==========" + RESET);

            System.out.println("1. Add Toppings");
            System.out.println("2. Remove Toppings");
            System.out.println("3. View Selected Toppings");
            System.out.println("4. Finish");
            System.out.print(YELLOW + "Select an option: " + RESET);

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                boolean adding = true;

                while (adding) {
                    selectToppings(scanner, menu, food);

                    System.out.println("1. Add More Toppings");
                    System.out.println("2. Finish");
                    System.out.print(YELLOW + "Select an option: " + RESET);

                    String next = scanner.nextLine().trim();

                    if (next.equals("2")) adding = false;
                    else if (!next.equals("1")) {
                        System.out.println(RED + "Invalid selection." + RESET);
                    }
                }

            } else if (choice.equals("2")) {
                removeSignatureTopping(scanner, food);

            } else if (choice.equals("3")) {
                if (food.getSelectedToppings().isEmpty()) {
                    System.out.println(YELLOW + "No additional toppings selected." + RESET);
                } else {
                    System.out.println(GREEN + "\n========== SELECTED TOPPINGS ==========" + RESET);

                    for (Topping topping : food.getSelectedToppings()) {
                        System.out.println(WHITE + "- " + topping.getName() + RESET);
                    }
                }

            } else if (choice.equals("4")) {
                customizing = false;

            } else {
                System.out.println(RED + "Invalid selection." + RESET);
            }

            if (customizing) {
                System.out.printf(GREEN + "Current total: $%.2f%n" + RESET,
                        food.calculatePrice());
            }
        }
    }

    // ADD DRINK

    public static void addDrink(
            Scanner scanner, Menu menu, Order order) {

        System.out.println(GREEN + "\n============= ADD DRINK =============" + RESET);
        menu.displayDrinks();
        System.out.println(RED + "0. Back" + RESET);
        System.out.print(YELLOW + "Select a drink: " + RESET);

        String choice = scanner.nextLine().trim();
        if (choice.equals("0")) return;

        String[] drinks = {"Palm Wine", "Foléré", "Ginger Juice"};

        try {
            int number = Integer.parseInt(choice);

            if (number < 1 || number > drinks.length) {
                System.out.println(RED + "Invalid drink selection." + RESET);
                return;
            }

            String size = selectSize(scanner, true);
            if (size.isEmpty()) return;

            Drink drink = new Drink(drinks[number - 1], size);
            order.addItem(drink);

            System.out.println(GREEN + "Drink added successfully!" + RESET);
            System.out.printf(YELLOW + "Price: $%.2f%n" + RESET,
                    drink.calculatePrice());

        } catch (NumberFormatException e) {
            System.out.println(RED + "Invalid drink selection." + RESET);
        }
    }

    // ADD MAIN SIDE

    public static void addSide(
            Scanner scanner, Menu menu, Order order) {

        System.out.println(GREEN + "\n============= ADD MAIN SIDE =============" + RESET);
        menu.displaySides();
        System.out.println(RED + "0. Back" + RESET);
        System.out.print(YELLOW + "Select a side: " + RESET);

        String choice = scanner.nextLine().trim();
        if (choice.equals("0")) return;

        String sideName = "";

        if (choice.equals("1")) sideName = "White Rice";
        else if (choice.equals("2")) sideName = "Fried Plantains";

        if (sideName.isEmpty()) {
            System.out.println(RED + "Invalid side selection." + RESET);
            return;
        }

        Side side = new Side(sideName);
        order.addItem(side);

        System.out.println(GREEN + "Main side added successfully!" + RESET);
        System.out.printf(YELLOW + "Price: $%.2f%n" + RESET,
                side.calculatePrice());
    }

    // REMOVE ITEM FROM ORDER

    public static void removeItem(Scanner scanner, Order order) {

        ArrayList<MenuItem> items = order.getItems();

        if (items.isEmpty()) {
            System.out.println(RED + "There are no items to remove." + RESET);
            return;
        }

        order.displayOrder();

        System.out.print(YELLOW + "Enter item number to remove (0 to cancel): " + RESET);

        try {
            int number = Integer.parseInt(scanner.nextLine().trim());

            if (number == 0) return;

            if (number >= 1 && number <= items.size()) {
                order.removeItem(number - 1);
                System.out.println(GREEN + "Item removed successfully!" + RESET);
            } else {
                System.out.println(RED + "Invalid item number." + RESET);
            }

        } catch (NumberFormatException e) {
            System.out.println(RED + "Please enter a valid number." + RESET);
        }
    }
}