// VATPriceCalculator.java
// This program calculates the total price including VAT.

import java.util.Scanner;

public class VATPriceCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the product price (without VAT): ");
        double price = scanner.nextDouble();

        System.out.print("Enter the VAT rate (in %): ");
        double vatRate = scanner.nextDouble();

        double totalPrice = price + (price * vatRate / 100);
        System.out.println("The total price including VAT is: " + totalPrice);

        scanner.close();
    }
}
