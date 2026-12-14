/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q3;

/**
 *
 * @author pokxu
 */
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class L7Q3 {

    public static void main(String[] args) {
        try {
            Scanner in = new Scanner(new FileInputStream("input.txt"));
            PrintWriter out = new PrintWriter(new FileOutputStream("reverse.txt"));

            while (in.hasNextLine()) {
                String line = in.nextLine();
                String reversed = "";
                for (int i = line.length() - 1; i >= 0; i--) {
                    reversed += line.charAt(i);
                }
                out.println(reversed);
            }

            in.close();
            out.close();
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}