
package org.example;

public class Drink extends MenuItem {

    private String size;
    private double price;

    public Drink(String drinkName, String size) {
        super(drinkName);

        this.size = size;

        if (size.equalsIgnoreCase("Small")) {
            price = 2.00;
        } else if (size.equalsIgnoreCase("Medium")) {
            price = 2.50;
        } else if (size.equalsIgnoreCase("Large")) {
            price = 3.00;
        } else {
            throw new IllegalArgumentException("Invalid drink size.");
        }
    }

    public String getSize() {
        return size;
    }

    @Override
    public double calculatePrice() {
        return price;
    }

    public void displayDetails() {
        System.out.println("Drink: " + getName());
        System.out.println("Size: " + size);
        System.out.printf("Price: $%.2f%n", calculatePrice());
    }
}
