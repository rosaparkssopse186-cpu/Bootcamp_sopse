
package org.example;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Receipt {

    public void saveReceipt(Order order) {

        if (!order.isValid()) {
            System.out.println("Cannot save an empty order.");
            return;
        }

        File folder = new File("receipts");

        if (!folder.exists()) {
            folder.mkdir();
        }

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter dateFormatter =
                DateTimeFormatter.ofPattern("M/d/yyyy");

        DateTimeFormatter timeFormatter =
                DateTimeFormatter.ofPattern("hh:mm a");

        String fileName = createFileName();

        try {

            FileWriter writer = new FileWriter(
                    new File(folder, fileName));

            writer.write("==================================\n");
            writer.write("          MAISON D'AFRIQUE\n");
            writer.write("          A Taste of Cameroon\n");
            writer.write("==================================\n\n");

            writer.write("Purchase Date: " + now.format(dateFormatter) + "\n");
            writer.write("Purchase Time: " + now.format(timeFormatter) + "\n\n");

            writer.write("========== ORDER DETAILS ==========\n\n");

            for (MenuItem item : order.getItems()) {

                if (item instanceof FoodItem) {

                    FoodItem food = (FoodItem) item;

                    writer.write("Food: " + food.getName() + "\n");
                    writer.write("Category: " + food.getFoodCategory() + "\n");
                    writer.write("Size: " + food.getSize() + "\n");

                    if (food.getSignatureIngredients() != null
                            && !food.getSignatureIngredients().isEmpty()) {

                        writer.write("Included Signature Ingredients: "
                                + food.getSignatureIngredients() + "\n");
                    }

                    if (!food.getOptionalAccompaniment().isEmpty()) {
                        writer.write("Optional Accompaniment: "
                                + food.getOptionalAccompaniment() + "\n");
                    }

                    writer.write("Toppings:\n");

                    if (food.getSelectedToppings().isEmpty()) {
                        writer.write("- None\n");
                    } else {
                        for (Topping topping : food.getSelectedToppings()) {
                            writer.write("- " + topping.getName() + "\n");
                        }
                    }

                    writer.write("Condiments: ");

                    if (food.getCondiments() == null
                            || food.getCondiments().isEmpty()) {
                        writer.write("None\n");
                    } else {
                        writer.write(food.getCondiments() + "\n");
                    }

                    writer.write("Included Sides:\n");

                    if (food.getIncludedSides().isEmpty()) {
                        writer.write("- None\n");
                    } else {
                        for (String side : food.getIncludedSides()) {
                            writer.write("- " + side + "\n");
                        }
                    }

                    String instructions = food.getSpecialOption();

                    if (instructions == null || instructions.isEmpty()) {
                        writer.write("Special Instructions: None\n");
                    } else {
                        writer.write("Special Instructions: "
                                + instructions + "\n");
                    }

                } else if (item instanceof Drink) {

                    Drink drink = (Drink) item;

                    writer.write("Drink: " + drink.getName() + "\n");
                    writer.write("Size: " + drink.getSize() + "\n");

                } else if (item instanceof Side) {

                    writer.write("Side: " + item.getName() + "\n");
                }

                writer.write(String.format("Price: $%.2f%n",
                        item.calculatePrice()));

                writer.write("\n");
            }

            writer.write("----------------------------------\n");
            writer.write(String.format("TOTAL: $%.2f%n",
                    order.calculateTotal()));

            writer.write("\n==================================\n");
            writer.write("       Thank you for visiting!\n");
            writer.write("==================================\n");

            writer.close();

            System.out.println("\nReceipt saved successfully!");
            System.out.println("Purchase Date: " + now.format(dateFormatter));
            System.out.println("Purchase Time: " + now.format(timeFormatter));

        } catch (IOException e) {

            System.out.println("Error saving receipt: " + e.getMessage());
        }
    }

    private String createFileName() {

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        return now.format(formatter) + ".txt";
    }
}