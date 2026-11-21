/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l5q3;
import java.util.Random;
import java.util.Scanner;
/**
 *
 * @author pokxu
 */
public class L5Q3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter number of employees (N): ");
        int n = sc.nextInt();

        int[][] workHours = new int[n][7];

        for (int i = 0; i < n; i++) {
            int total = 0;
            System.out.print("Employee " + (i + 1) + " work hours: ");
            for (int j = 0; j < 7; j++) {
                workHours[i][j] = rand.nextInt(8) + 1;
                System.out.print(workHours[i][j] + " ");
                total += workHours[i][j];
            }
            System.out.println("| Total hours: " + total);
        }
    }
}