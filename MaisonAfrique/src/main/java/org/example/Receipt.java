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

                writer.write(item.getName() + "\n");

                if (item instanceof FoodItem) {
                    FoodItem food = (FoodItem) item;
                    writer.write("Size: " + food.getSize() + "\n");
                }

                if (item instanceof Drink) {
                    Drink drink = (Drink) item;
                    writer.write("Size: " + drink.getSize() + "\n");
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