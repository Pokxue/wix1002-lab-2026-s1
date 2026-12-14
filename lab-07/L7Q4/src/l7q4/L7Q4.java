/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q4;

/**
 *
 * @author pokxu
 */
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class L7Q4 {

    public static void main(String[] args) {
        int charCount = 0;
        int wordCount = 0;
        int lineCount = 0;

        try {
            Scanner in = new Scanner(new FileInputStream("input.txt"));
            while (in.hasNextLine()) {
                String line = in.nextLine();
                lineCount++;
                charCount += line.length();
                if (!line.trim().isEmpty()) {
                    String[] words = line.split(" ");
                    wordCount += words.length;
                }
            }
            in.close();

            System.out.println("Number of characters: " + charCount);
            System.out.println("Number of words: " + wordCount);
            System.out.println("Number of lines: " + lineCount);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}