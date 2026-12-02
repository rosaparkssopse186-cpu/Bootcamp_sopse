
package org.example;

import java.util.ArrayList;

public class FoodItem extends MenuItem {

    private String foodCategory;
    private String size;
    private double basePrice;
    private ArrayList<Topping> selectedToppings;
    private String condiments;
    private ArrayList<String> includedSides;
    private String optionalAccompaniment;
    private String specialOption;

    public FoodItem(String foodName, String foodCategory, String size) {
        super(foodName);

        this.foodCategory = foodCategory;
        this.size = size;
        this.selectedToppings = new ArrayList<>();
        this.condiments = "";
        this.includedSides = new ArrayList<>();
        this.optionalAccompaniment = "";
        this.specialOption = "";

        if (size.equalsIgnoreCase("Small")) {
            basePrice = 10.00;
        } else if (size.equalsIgnoreCase("Medium")) {
            basePrice = 15.00;
        } else if (size.equalsIgnoreCase("Large")) {
            basePrice = 20.00;
        } else {
            throw new IllegalArgumentException("Invalid food size.");
        }
    }

    public void addTopping(Topping topping) {
        selectedToppings.add(topping);
    }

    public void removeTopping(Topping topping) {
        selectedToppings.remove(topping);
    }

    public void setCondiments(String condiments) {
        this.condiments = condiments;
    }

    public String getCondiments() {
        return condiments;
    }

    public void addIncludedSide(String side) {
        if (!includedSides.contains(side)) {
            includedSides.add(side);
        }
    }

    public ArrayList<String> getIncludedSides() {
        return new ArrayList<>(includedSides);
    }

    public void setOptionalAccompaniment(String optionalAccompaniment) {
        this.optionalAccompaniment = optionalAccompaniment;
    }

    public String getOptionalAccompaniment() {
        return optionalAccompaniment;
    }

    public void setSpecialOption(String specialOption) {
        this.specialOption = specialOption == null ? "" : specialOption.trim();
    }

    public String getSpecialOption() {
        return specialOption;
    }

    public String getFoodCategory() {
        return foodCategory;
    }

    public String getSize() {
        return size;
    }

    public ArrayList<Topping> getSelectedToppings() {
        return selectedToppings;
    }

    @Override
    public double calculatePrice() {
        double total = basePrice;

        int sizeNumber = 1;

        if (size.equalsIgnoreCase("Medium")) {
            sizeNumber = 2;
        } else if (size.equalsIgnoreCase("Large")) {
            sizeNumber = 3;
        }

        for (Topping topping : selectedToppings) {
            total += topping.getPrice(sizeNumber);
        }

        return total;
    }

    public void displayDetails() {
        System.out.println("Food: " + getName());
        System.out.println("Category: " + foodCategory);
        System.out.println("Size: " + size);

        System.out.println("Selected Toppings:");

        if (selectedToppings.isEmpty()) {
            System.out.println("- None");
        } else {
            for (Topping topping : selectedToppings) {
                System.out.println("- " + topping.getName());
            }
        }

        System.out.println("Condiments: " + condiments);

        System.out.println("Included Sides:");

        if (includedSides.isEmpty()) {
            System.out.println("- None");
        } else {
            for (String side : includedSides) {
                System.out.println("- " + side);
            }
        }

        if (!optionalAccompaniment.isEmpty()) {
            System.out.println("Optional Accompaniment: " + optionalAccompaniment);
        }

        if (specialOption.isEmpty()) {
            System.out.println("Special Instructions: None");
        } else {
            System.out.println("Special Instructions: " + specialOption);
        }

        System.out.println("Total: $" + calculatePrice());
    }
}