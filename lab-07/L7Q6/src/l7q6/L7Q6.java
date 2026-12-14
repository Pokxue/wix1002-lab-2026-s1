/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q6;

/**
 *
 * @author pokxu
 */
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class L7Q6 {

    public static void main(String[] args) {
        String[] productIDs = new String[100];
        String[] productNames = new String[100];
        double[] productPrices = new double[100];
        int productCount = 0;

        try {
            Scanner productIn = new Scanner(new FileInputStream("product.txt"));
            while (productIn.hasNextLine()) {
                String line = productIn.nextLine().trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split(",");
                    productIDs[productCount] = parts[0].trim();
                    productNames[productCount] = parts[1].trim();
                    productPrices[productCount] = Double.parseDouble(parts[2].trim());
                    productCount++;
                }
            }
            productIn.close();

            System.out.printf("%-12s%-25s%-12s%-15s%-12s%n", "ProductID", "ProductName", "Quantity", "PricePerUnit", "Total");

            Scanner orderIn = new Scanner(new FileInputStream("order.txt"));
            while (orderIn.hasNextLine()) {
                String line = orderIn.nextLine().trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split(",");
                    String orderProductID = parts[1].trim();
                    int quantity = Integer.parseInt(parts[2].trim());

                    for (int i = 0; i < productCount; i++) {
                        if (productIDs[i].equals(orderProductID)) {
                            double total = quantity * productPrices[i];
                            System.out.printf("%-12s%-25s%-12d%-15.2f%-12.2f%n", productIDs[i], productNames[i], quantity, productPrices[i], total);
                            break;
                        }
                    }
                }
            }
            orderIn.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}