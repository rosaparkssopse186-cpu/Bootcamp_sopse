
package org.example;

public class Topping {

    private String name;
    private boolean isPremium;
    private double size1Price;
    private double size2Price;
    private double size3Price;

    public Topping(String name, boolean isPremium,
                   double size1Price, double size2Price,
                   double size3Price) {

        this.name = name;
        this.isPremium = isPremium;
        this.size1Price = size1Price;
        this.size2Price = size2Price;
        this.size3Price = size3Price;
    }

    public String getName() {
        return name;
    }

    public boolean isPremium() {
        return isPremium;
    }

    public double getPrice(int size) {

        if (size == 1) {
            return size1Price;
        } else if (size == 2) {
            return size2Price;
        } else if (size == 3) {
            return size3Price;
        }

        return 0.0;
    }
}
