/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l5q5;
import java.util.Random;
import java.util.Scanner;
/**
 *
 * @author pokxu
 */
public class L5Q5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[20];

        System.out.println("A list of 20 random integer within 0 to 100");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(101);
            System.out.print(arr[i] + (i < arr.length - 1 ? ", " : "\n"));
        }

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println("Array in descending order");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + (i < arr.length - 1 ? ", " : "\n"));
        }

        System.out.print("Enter a number to search: ");
        int target = sc.nextInt();

        int linearLoops = 0;
        boolean linearFound = false;
        for (int i = 0; i < arr.length; i++) {
            linearLoops++;
            if (arr[i] == target) {
                linearFound = true;
                break;
            }
        }
        if (linearFound) {
            System.out.println(target + " found");
            System.out.println("Linear Search - " + linearLoops + " loop(s)");
        } else {
            System.out.println(target + " not found (Linear Search - " + linearLoops + " loop(s))");
        }

        int low = 0, high = arr.length - 1;
        int binaryLoops = 0;
        boolean binaryFound = false;
        while (low <= high) {
            binaryLoops++;
            int mid = (low + high) / 2;
            if (arr[mid] == target) {
                binaryFound = true;
                break;
            } else if (arr[mid] < target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        if (binaryFound) {
            System.out.println(target + " found");
            System.out.println("Binary Search - " + binaryLoops + " loop(s)");
        } else {
            System.out.println(target + " not found (Binary Search - " + binaryLoops + " loop(s))");
        }
    }
}