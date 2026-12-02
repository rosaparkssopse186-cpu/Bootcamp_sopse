
package org.example;

import java.util.Scanner;
import java.util.ArrayList;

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

                System.out.println("\nNew order started!");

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
                    System.out.println("8. Back to Main Menu");
                    System.out.print("Select an option: ");

                    String orderChoice = scanner.nextLine().trim();

                    if (orderChoice.equals("1")) {

                        addFoodItem(scanner, menu, order);

                    } else if (orderChoice.equals("2")) {

                        addDrink(scanner, menu, order);

                    } else if (orderChoice.equals("3")) {

                        addSide(scanner, menu, order);

                    } else if (orderChoice.equals("4")) {

                        order.displayOrder();

                    } else if (orderChoice.equals("5")) {

                        removeItem(scanner, order);

                    } else if (orderChoice.equals("6")) {

                        if (order.isValid()) {

                            System.out.println("\n===== CHECKOUT =====");
                            order.displayOrder();

                            String confirm = "";

                            while (!confirm.equalsIgnoreCase("Y")
                                    && !confirm.equalsIgnoreCase("N")) {

                                System.out.print(
                                        "\nConfirm and save this order? (Y/N): ");

                                confirm = scanner.nextLine().trim();

                                if (!confirm.equalsIgnoreCase("Y")
                                        && !confirm.equalsIgnoreCase("N")) {

                                    System.out.println(
                                            "Invalid response. Please enter Y or N.");
                                }
                            }

                            if (confirm.equalsIgnoreCase("Y")) {

                                receipt.saveReceipt(order);
                                ordering = false;

                            } else {

                                System.out.println(
                                        "Checkout cancelled. You can continue editing your order.");
                            }

                        } else {

                            System.out.println("\nYour order is empty.");

                            System.out.println(
                                    "Add food, a drink, or a main side before checkout.");
                        }

                    } else if (orderChoice.equals("7")) {

                        String confirm = "";

                        while (!confirm.equalsIgnoreCase("Y")
                                && !confirm.equalsIgnoreCase("N")) {

                            System.out.print(
                                    "\nAre you sure you want to cancel this order? (Y/N): ");

                            confirm = scanner.nextLine().trim();

                            if (!confirm.equalsIgnoreCase("Y")
                                    && !confirm.equalsIgnoreCase("N")) {

                                System.out.println(
                                        "Invalid response. Please enter Y or N.");
                            }
                        }

                        if (confirm.equalsIgnoreCase("Y")) {

                            order.cancelOrder();
                            ordering = false;

                        } else {

                            System.out.println("Order cancellation stopped.");
                        }

                    } else if (orderChoice.equals("8")) {

                        if (order.isValid()) {

                            String confirmBack = "";

                            while (!confirmBack.equalsIgnoreCase("Y")
                                    && !confirmBack.equalsIgnoreCase("N")) {

                                System.out.print(
                                        "\nGoing back will cancel your order. Continue? (Y/N): ");

                                confirmBack = scanner.nextLine().trim();

                                if (!confirmBack.equalsIgnoreCase("Y")
                                        && !confirmBack.equalsIgnoreCase("N")) {

                                    System.out.println(
                                            "Invalid response. Please enter Y or N.");
                                }
                            }

                            if (confirmBack.equalsIgnoreCase("Y")) {

                                order.cancelOrder();
                                ordering = false;

                            } else {

                                System.out.println(
                                        "Okay, you can continue your order.");
                            }

                        } else {

                            System.out.println("\nReturning to main menu...");
                            ordering = false;
                        }

                    } else {

                        System.out.println(
                                "Invalid selection. Please try again.");
                    }
                }

            } else if (choice.equals("2")) {

                System.out.println(
                        "\nThank you for visiting Maison D'Afrique!");

            } else if (choice.equals("3")) {

                System.out.println("\n==================================");
                System.out.println(
                        "  Thank you for visiting Maison D'Afrique!");
                System.out.println(
                        "  We hope to see you again soon.");
                System.out.println("==================================");

                running = false;

            } else {

                System.out.println(
                        "Invalid selection. Please try again.");
            }
        }

        scanner.close();
    }

    // ADD FOOD ITEM

    public static void addFoodItem(
            Scanner scanner, Menu menu, Order order) {

        System.out.println("\n===== ADD FOOD ITEM =====");

        String categoryName = "";
        int category = 0;

        while (category == 0) {

            menu.displayFoodCategories();

            System.out.println("0. Back to New Order Menu");
            System.out.print("\nSelect a food category: ");

            String categoryChoice = scanner.nextLine().trim();

            if (categoryChoice.equals("1")) {

                category = 1;
                categoryName = "Traditional Meals";

            } else if (categoryChoice.equals("2")) {

                category = 2;
                categoryName = "Street Food";

            } else if (categoryChoice.equals("3")) {

                category = 3;
                categoryName = "Grilled & Barbecue";

            } else if (categoryChoice.equals("4")) {

                category = 4;
                categoryName = "Soups & Stews";

            } else if (categoryChoice.equals("0")) {

                System.out.println("Returning to New Order Menu...");
                return;

            } else {

                System.out.println(
                        "Invalid food category. Please try again.");
            }
        }

        // MEAL SELECTION

        String mealName = "";

        while (mealName.isEmpty()) {

            menu.displayFoodItems(category);

            System.out.print("\nSelect a meal: ");
            String mealChoice = scanner.nextLine().trim();

            if (category == 1) {

                if (mealChoice.equals("1")) {
                    mealName = "Fufu Corn & Njama Njama";
                } else if (mealChoice.equals("2")) {
                    mealName = "Eru & Water Fufu";
                } else if (mealChoice.equals("3")) {
                    mealName = "Ndole, Sweet Plantains & Fermented Cassava";
                }

            } else if (category == 2) {

                if (mealChoice.equals("1")) {
                    mealName = "Puff-Puff and Beans";
                } else if (mealChoice.equals("2")) {
                    mealName = "Suya";
                } else if (mealChoice.equals("3")) {
                    mealName = "Roasted Corn";
                }

            } else if (category == 3) {

                if (mealChoice.equals("1")) {
                    mealName = "Poisson Braisé (Grilled Fish)";
                } else if (mealChoice.equals("2")) {
                    mealName = "Poulet Braisé (Grilled Chicken)";
                } else if (mealChoice.equals("3")) {
                    mealName = "Grilled Meat";
                }

            } else if (category == 4) {

                if (mealChoice.equals("1")) {
                    mealName = "Pepper Soup";
                } else if (mealChoice.equals("2")) {
                    mealName = "Tomato Stew";
                }
            }

            if (mealName.isEmpty()) {

                System.out.println(
                        "Invalid meal selection. Please try again.");
            }
        }

        // SELECT FOOD SIZE

        String size = "";
        int sizeNumber = 0;

        while (sizeNumber == 0) {

            System.out.println("\n===== SELECT FOOD SIZE =====");
            System.out.println("1. Small - $10.00");
            System.out.println("2. Medium - $15.00");
            System.out.println("3. Large - $20.00");

            System.out.print("Select a size: ");
            String sizeChoice = scanner.nextLine().trim();

            if (sizeChoice.equals("1")) {

                size = "Small";
                sizeNumber = 1;

            } else if (sizeChoice.equals("2")) {

                size = "Medium";
                sizeNumber = 2;

            } else if (sizeChoice.equals("3")) {

                size = "Large";
                sizeNumber = 3;

            } else {

                System.out.println(
                        "Invalid size selection. Please try again.");
            }
        }

        FoodItem food = new FoodItem(mealName, categoryName, size);

        // OPTIONAL AFRICAN PEAR ACCOMPANIMENT

        if (mealName.equals("Roasted Corn")) {

            String answer = "";

            while (!answer.equalsIgnoreCase("Y")
                    && !answer.equalsIgnoreCase("N")) {

                System.out.print(
                        "\nWould you like African Pear with your Roasted Corn? (Y/N): ");

                answer = scanner.nextLine().trim();

                if (answer.equalsIgnoreCase("Y")) {

                    food.setOptionalAccompaniment("African Pear");

                    System.out.println("African Pear added successfully!");

                } else if (answer.equalsIgnoreCase("N")) {

                    System.out.println(
                            "No additional accompaniment selected.");

                } else {

                    System.out.println(
                            "Invalid response. Please enter Y or N.");
                }
            }
        }

        // CUSTOMER TOPPING CUSTOMIZATION

        System.out.println("\n===== CUSTOMIZE YOUR MEAL =====");

        menu.displayToppings();

        System.out.println("\nEnter multiple topping names separated by commas.");
        System.out.println("Example: Chicken, Avocado, Spinach");
        System.out.println("Enter 0 when you are finished.");

        boolean selectingToppings = true;

        while (selectingToppings) {

            System.out.print("\nSelect topping(s): ");
            String toppingInput = scanner.nextLine().trim();

            if (toppingInput.equals("0")) {

                selectingToppings = false;

            } else {

                String[] toppingNames = toppingInput.split(",");

                for (String name : toppingNames) {

                    String toppingName = name.trim();

                    if (toppingName.isEmpty()) {
                        continue;
                    }

                    Topping topping = menu.findTopping(toppingName);

                    if (topping == null) {

                        System.out.println(
                                toppingName + " was not found. Please check the name.");

                    } else {

                        boolean alreadySelected = false;

                        for (Topping selected : food.getSelectedToppings()) {

                            if (selected.getName().equalsIgnoreCase(
                                    topping.getName())) {

                                alreadySelected = true;
                                break;
                            }
                        }

                        if (alreadySelected) {

                            System.out.println(
                                    topping.getName() + " is already selected.");

                        } else {

                            food.addTopping(topping);

                            double toppingPrice =
                                    topping.getPrice(sizeNumber);

                            System.out.println(
                                    topping.getName() + " added successfully!");

                            if (topping.isPremium()) {

                                System.out.printf(
                                        "Additional cost: $%.2f%n",
                                        toppingPrice);

                            } else {

                                System.out.println(
                                        "Additional cost: Free");
                            }
                        }
                    }
                }

                System.out.printf(
                        "Current food total: $%.2f%n",
                        food.calculatePrice());
            }
        }

        // CUSTOMER CONDIMENT CUSTOMIZATION

        System.out.println("\n===== CONDIMENT CUSTOMIZATION =====");

        menu.displayCondiments();

        System.out.println("\nEnter condiment names separated by commas.");
        System.out.println("Example: House Pepper Sauce, Garlic Sauce");
        System.out.println("You can also use shorter names like Pepper or Garlic.");
        System.out.println("Enter 0 when finished.");

        boolean selectingCondiments = true;
        ArrayList<String> selectedCondiments = new ArrayList<>();

        while (selectingCondiments) {

            System.out.print("\nSelect condiment(s): ");
            String condimentInput = scanner.nextLine().trim();

            if (condimentInput.equals("0")) {

                selectingCondiments = false;

            } else {

                String[] condimentNames = condimentInput.split(",");

                for (String name : condimentNames) {

                    String condimentName = name.trim();

                    if (condimentName.isEmpty()) {
                        continue;
                    }

                    String officialCondiment =
                            menu.findCondiment(condimentName);

                    if (officialCondiment != null) {

                        boolean alreadySelected = false;

                        for (String selected : selectedCondiments) {

                            if (selected.equalsIgnoreCase(officialCondiment)) {
                                alreadySelected = true;
                                break;
                            }
                        }

                        if (alreadySelected) {

                            System.out.println(
                                    officialCondiment + " is already selected.");

                        } else {

                            selectedCondiments.add(officialCondiment);

                            System.out.println(
                                    officialCondiment + " added successfully!");
                        }

                    } else {

                        System.out.println(
                                condimentName
                                        + " is not available. Please check the name.");
                    }
                }

                if (!selectedCondiments.isEmpty()) {

                    System.out.println(
                            "Selected condiments: "
                                    + String.join(", ", selectedCondiments));
                }
            }
        }

        food.setCondiments(String.join(", ", selectedCondiments));

        // CUSTOMER INCLUDED SIDE CUSTOMIZATION

        selectIncludedSides(scanner, food);

        // CUSTOMER SPECIAL INSTRUCTIONS

        System.out.println("\n===== SPECIAL INSTRUCTIONS =====");
        System.out.println(
                "Examples: No onions, Extra spicy, Sauce on the side.");
        System.out.println(
                "Press Enter if you have no special instructions.");

        System.out.print("Enter special instructions: ");
        String specialInstructions = scanner.nextLine().trim();

        food.setSpecialOption(specialInstructions);

        // ADD FOOD TO ORDER

        order.addItem(food);

        System.out.println("\nFood added successfully!");
        System.out.println("Meal: " + mealName);
        System.out.println("Category: " + categoryName);
        System.out.println("Size: " + size);

        if (!food.getOptionalAccompaniment().isEmpty()) {

            System.out.println(
                    "Optional Accompaniment: "
                            + food.getOptionalAccompaniment());
        }

        if (!selectedCondiments.isEmpty()) {

            System.out.println(
                    "Condiments: " + food.getCondiments());

        } else {

            System.out.println("Condiments: None");
        }

        System.out.println("Included Sides:");

        if (food.getIncludedSides().isEmpty()) {

            System.out.println("- None");

        } else {

            for (String side : food.getIncludedSides()) {
                System.out.println("- " + side);
            }
        }

        if (food.getSpecialOption().isEmpty()) {

            System.out.println("Special Instructions: None");

        } else {

            System.out.println(
                    "Special Instructions: " + food.getSpecialOption());
        }

        System.out.printf(
                "Total Food Price: $%.2f%n",
                food.calculatePrice());
    }

    // CUSTOMER INCLUDED SIDE SELECTION

    public static void selectIncludedSides(
            Scanner scanner, FoodItem food) {

        System.out.println("\n===== INCLUDED SIDES =====");

        System.out.println("1. Boiled Plantains");
        System.out.println("2. Boiled Yams");
        System.out.println("3. Fermented Cassava");
        System.out.println("4. Water Fufu");
        System.out.println("0. Finish Selecting Sides");

        boolean selectingSides = true;

        while (selectingSides) {

            System.out.print("\nSelect an included side: ");
            String choice = scanner.nextLine().trim();

            String sideName = "";

            if (choice.equals("1")) {
                sideName = "Boiled Plantains";

            } else if (choice.equals("2")) {
                sideName = "Boiled Yams";

            } else if (choice.equals("3")) {
                sideName = "Fermented Cassava";

            } else if (choice.equals("4")) {
                sideName = "Water Fufu";

            } else if (choice.equals("0")) {
                selectingSides = false;

            } else {
                System.out.println(
                        "Invalid selection. Please try again.");
            }

            if (!sideName.isEmpty()) {

                int previousSize = food.getIncludedSides().size();

                food.addIncludedSide(sideName);

                if (food.getIncludedSides().size() > previousSize) {

                    System.out.println(sideName + " added successfully!");
                    System.out.println("Additional cost: Free");

                } else {

                    System.out.println(sideName + " is already selected.");
                }
            }
        }
    }

    // ADD DRINK

    public static void addDrink(
            Scanner scanner, Menu menu, Order order) {

        System.out.println("\n===== ADD DRINK =====");

        String drinkName = "";

        while (drinkName.isEmpty()) {

            menu.displayDrinks();

            System.out.println("0. Back to New Order Menu");
            System.out.print("\nSelect a drink: ");

            String drinkChoice = scanner.nextLine().trim();

            if (drinkChoice.equals("1")) {
                drinkName = "Palm Wine";

            } else if (drinkChoice.equals("2")) {
                drinkName = "Foléré";

            } else if (drinkChoice.equals("3")) {
                drinkName = "Ginger Juice";

            } else if (drinkChoice.equals("0")) {
                System.out.println("Returning to New Order Menu...");
                return;

            } else {
                System.out.println(
                        "Invalid drink selection. Please try again.");
            }
        }

        String size = "";

        while (size.isEmpty()) {

            System.out.println("\n===== SELECT DRINK SIZE =====");
            System.out.println("1. Small - $2.00");
            System.out.println("2. Medium - $2.50");
            System.out.println("3. Large - $3.00");
            System.out.println("0. Cancel Drink");

            System.out.print("Select a size: ");
            String sizeChoice = scanner.nextLine().trim();

            if (sizeChoice.equals("1")) {
                size = "Small";

            } else if (sizeChoice.equals("2")) {
                size = "Medium";

            } else if (sizeChoice.equals("3")) {
                size = "Large";

            } else if (sizeChoice.equals("0")) {
                System.out.println("Drink selection cancelled.");
                return;

            } else {
                System.out.println(
                        "Invalid drink size. Please try again.");
            }
        }

        Drink drink = new Drink(drinkName, size);

        order.addItem(drink);

        System.out.println("\nDrink added successfully!");
        System.out.println("Drink: " + drinkName);
        System.out.println("Size: " + size);

        System.out.printf(
                "Price: $%.2f%n",
                drink.calculatePrice());
    }

    // ADD MAIN SIDE

    public static void addSide(
            Scanner scanner, Menu menu, Order order) {

        System.out.println("\n===== ADD MAIN SIDE =====");

        String sideName = "";

        while (sideName.isEmpty()) {

            menu.displaySides();

            System.out.println("0. Back to New Order Menu");
            System.out.print("\nSelect a side: ");

            String sideChoice = scanner.nextLine().trim();

            if (sideChoice.equals("1")) {
                sideName = "White Rice";

            } else if (sideChoice.equals("2")) {
                sideName = "Fried Plantains";

            } else if (sideChoice.equals("0")) {
                System.out.println("Returning to New Order Menu...");
                return;

            } else {
                System.out.println(
                        "Invalid side selection. Please try again.");
            }
        }

        Side side = new Side(sideName);

        order.addItem(side);

        System.out.println("\nMain side added successfully!");
        System.out.println("Side: " + sideName);

        System.out.printf(
                "Price: $%.2f%n",
                side.calculatePrice());
    }

    // REMOVE ITEM

    public static void removeItem(
            Scanner scanner, Order order) {

        boolean removing = true;

        while (removing) {

            ArrayList<MenuItem> items = order.getItems();

            if (items.isEmpty()) {

                System.out.println("\nThere are no items to remove.");
                return;
            }

            order.displayOrder();

            System.out.println("0. Cancel");
            System.out.print("\nEnter the item number to remove: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("0")) {

                System.out.println("Remove item cancelled.");
                removing = false;

            } else {

                try {

                    int itemNumber = Integer.parseInt(choice);

                    if (itemNumber >= 1 && itemNumber <= items.size()) {

                        order.removeItem(itemNumber - 1);

                        System.out.println("Item removed successfully!");
                        removing = false;

                    } else {

                        System.out.println(
                                "Invalid item number. Please try again.");
                    }

                } catch (NumberFormatException e) {

                    System.out.println(
                            "Invalid entry. Please enter a number.");
                }
            }
        }
    }
}