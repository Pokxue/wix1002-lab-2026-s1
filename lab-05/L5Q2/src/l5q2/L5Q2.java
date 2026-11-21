/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l5q2;
import java.util.Random;
/**
 *
 * @author pokxu
 */
public class L5Q2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
     Random rand = new Random();
        int[] numbers = new int[10];
        boolean[] used = new boolean[21];
        int count = 0;

        while (count < 10) {
            int num = rand.nextInt(21);
            if (!used[num]) {
                used[num] = true;
                numbers[count] = num;
                count++;
            }
        }

        System.out.print("10 non-duplicate random integers: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
    }
    
}
