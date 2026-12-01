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

        String fileName = createFileName();

        try {
            FileWriter writer = new FileWriter(
                    new File(folder, fileName));

            writer.write("===== MAISON D'AFRIQUE =====\n");
            writer.write("A Taste of Cameroon\n\n");

            for (MenuItem item : order.getItems()) {
                writer.write(item.getName() + "\n");
                writer.write(String.format("Price: $%.2f%n",
                        item.calculatePrice()));
                writer.write("\n");
            }

            writer.write("----------------------------\n");
            writer.write(String.format("TOTAL: $%.2f%n",
                    order.calculateTotal()));

            writer.close();

            System.out.println("Receipt saved successfully!");
            System.out.println("Location: receipts/" + fileName);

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