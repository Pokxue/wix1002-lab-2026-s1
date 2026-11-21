/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l5q1;
import java.util.Random;
import java.util.Scanner;
/**
 *
 * @author pokxu
 */
public class L5Q1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter number of students (N): ");
        int n = sc.nextInt();

        int[] scores = new int[n];
        int sum = 0;
        int highest = -1;
        int lowest = 101;

        System.out.print("List of scores: ");
        for (int i = 0; i < n; i++) {
            scores[i] = rand.nextInt(101);
            System.out.print(scores[i] + " ");
            sum += scores[i];
            if (scores[i] > highest) highest = scores[i];
            if (scores[i] < lowest) lowest = scores[i];
        }

        double average = (double) sum / n;
        System.out.println("\nHighest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        System.out.printf("Average score: %.2f\n", average);
    }
}