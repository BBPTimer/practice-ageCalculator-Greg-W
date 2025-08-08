package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Take in an age from the user.
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // Calculate the years left until they are 100 years old.
        int yearsLeft = 100 - age;

        // Return a message to tell the user how many years they have until they are 100.
        System.out.println("You have " + yearsLeft + " years until you turn 100.");
    }
}