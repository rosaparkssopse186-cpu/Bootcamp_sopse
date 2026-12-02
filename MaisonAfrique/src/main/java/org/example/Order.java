
package org.example;

import java.util.ArrayList;

public class Order {

    private ArrayList<MenuItem> items;

    public Order() {
        items = new ArrayList<>();
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
        } else {
            System.out.println("Invalid item selection.");
        }
    }

    public double calculateTotal() {
        double total = 0.0;

        for (MenuItem item : items) {
            total += item.calculatePrice();
        }

        return total;
    }

    public void displayOrder() {

        System.out.println("\n===== MAISON D'AFRIQUE ORDER =====");

        if (items.isEmpty()) {

            System.out.println("Your order is empty.");

        } else {

            for (int i = 0; i < items.size(); i++) {

                MenuItem item = items.get(i);

                System.out.println("\nItem " + (i + 1));

                if (item instanceof FoodItem) {

                    FoodItem food = (FoodItem) item;

                    System.out.println("Food: " + food.getName());
                    System.out.println("Category: " + food.getFoodCategory());
                    System.out.println("Size: " + food.getSize());

                    if (!food.getOptionalAccompaniment().isEmpty()) {
                        System.out.println("Optional Accompaniment: "
                                + food.getOptionalAccompaniment());
                    }

                    System.out.println("Toppings:");

                    if (food.getSelectedToppings().isEmpty()) {
                        System.out.println("- None");
                    } else {
                        for (Topping topping : food.getSelectedToppings()) {
                            System.out.println("- " + topping.getName());
                        }
                    }

                    String condiments = food.getCondiments();

                    if (condiments == null || condiments.isEmpty()) {
                        System.out.println("Condiments: None");
                    } else {
                        System.out.println("Condiments: " + condiments);
                    }

                    System.out.println("Included Sides:");

                    if (food.getIncludedSides().isEmpty()) {
                        System.out.println("- None");
                    } else {
                        for (String side : food.getIncludedSides()) {
                            System.out.println("- " + side);
                        }
                    }

                    // Display customer special instructions
                    String instructions = food.getSpecialOption();

                    if (instructions == null || instructions.isEmpty()) {
                        System.out.println("Special Instructions: None");
                    } else {
                        System.out.println("Special Instructions: " + instructions);
                    }

                } else if (item instanceof Drink) {

                    Drink drink = (Drink) item;

                    System.out.println("Drink: " + drink.getName());
                    System.out.println("Size: " + drink.getSize());

                } else if (item instanceof Side) {

                    System.out.println("Side: " + item.getName());
                }

                System.out.printf("Price: $%.2f%n",
                        item.calculatePrice());
            }
        }

        System.out.println("--------------------------------");
        System.out.printf("Order Total: $%.2f%n", calculateTotal());
    }

    public boolean isValid() {

        boolean hasFood = false;
        boolean hasDrinkOrSide = false;

        for (MenuItem item : items) {

            if (item instanceof FoodItem) {
                hasFood = true;
            }

            if (item instanceof Drink || item instanceof Side) {
                hasDrinkOrSide = true;
            }
        }

        return hasFood || hasDrinkOrSide;
    }

    public void cancelOrder() {
        items.clear();
        System.out.println("Order cancelled.");
    }

    public ArrayList<MenuItem> getItems() {
        return new ArrayList<>(items);
    }
}
