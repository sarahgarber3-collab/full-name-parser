package com.pluralsight;

import java.util.Scanner;

public class ParserApp {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Please enter first last or first middle initial last name: ");
        String name = scan.nextLine();


        String[] splitInput = name.split(" ");
        if (splitInput.length == 2) {
            String firstName = splitInput[0].trim();
            String lastName = splitInput[1].trim();
            System.out.println("First name: " + firstName + "\n" + "Middle name: (none)" + "\n" + "Last Name: " + lastName);

        } else if (splitInput.length == 3) {
            String firstName = splitInput[0].trim();
            String middleName = splitInput[1].trim();
            String lastName = splitInput[2].trim();
            System.out.println("First name: " + firstName + "\n" + "Middle name: "  + middleName + "\n" + "Last name: " + lastName);
        } else {
            System.out.println(":(");
        }


    }
}






