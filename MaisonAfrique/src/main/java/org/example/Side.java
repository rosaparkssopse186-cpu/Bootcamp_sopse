
package org.example;

public class Side extends MenuItem {

    private double price;

    public Side(String sideName) {
        super(sideName);

        if (sideName.equalsIgnoreCase("White Rice")) {
            price = 5.00;

        } else if (sideName.equalsIgnoreCase("Fried Plantains")) {
            price = 4.00;

        } else {
            throw new IllegalArgumentException("Invalid side selection.");
        }
    }

    @Override
    public double calculatePrice() {
        return price;
    }

    public void displayDetails() {
        System.out.println("Side: " + getName());
        System.out.printf("Price: $%.2f%n", calculatePrice());
    }
}