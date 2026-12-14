/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q5;

/**
 *
 * @author pokxu
 */
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class L7Q5 {

    public static void main(String[] args) {
        try {
            ObjectInputStream in = new ObjectInputStream(new FileInputStream("person.dat"));
            int total = in.readInt();

            String[] names = new String[total];
            int[] ages = new int[total];
            char[] genders = new char[total];

            for (int i = 0; i < total; i++) {
                names[i] = in.readUTF();
                ages[i] = in.readInt();
                genders[i] = in.readChar();
            }
            in.close();

            for (int i = 0; i < total - 1; i++) {
                for (int j = 0; j < total - 1 - i; j++) {
                    if (names[j].compareToIgnoreCase(names[j + 1]) > 0) {
                        String tempName = names[j];
                        names[j] = names[j + 1];
                        names[j + 1] = tempName;

                        int tempAge = ages[j];
                        ages[j] = ages[j + 1];
                        ages[j + 1] = tempAge;

                        char tempGender = genders[j];
                        genders[j] = genders[j + 1];
                        genders[j + 1] = tempGender;
                    }
                }
            }

            for (int i = 0; i < total; i++) {
                String genderStr = (genders[i] == 'M' || genders[i] == 'm') ? "Male" : "Female";
                System.out.println("Name: " + names[i] + ", Age: " + ages[i] + ", Gender: " + genderStr);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}