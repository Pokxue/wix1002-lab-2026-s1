/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q1;

/**
 *
 * @author pokxu
 */

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class L7Q1 {

    public static void main(String[] args) {
        String[][] courses = {
            {"WXES1116", "Programming I"},
            {"WXES1115", "Data Structure"},
            {"WXES1110", "Operating System"},
            {"WXES1112", "Computing Mathematics I"}
        };

        try {
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("coursename.dat"));
            for (int i = 0; i < courses.length; i++) {
                out.writeUTF(courses[i][0]);
                out.writeUTF(courses[i][1]);
            }
            out.close();
        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a course code: ");
        String inputCode = sc.nextLine();
        boolean found = false;

        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("coursename.dat"));
            while (true) {
                String code = in.readUTF();
                String name = in.readUTF();
                if (code.equalsIgnoreCase(inputCode)) {
                    System.out.println("Course Name: " + name);
                    found = true;
                    break;
                }
            }
            in.close();
        } catch (EOFException e) {
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        if (!found) {
            System.out.println("Course code not found.");
        }
    }
}