package com.pluralsight;

import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number 1: ");
        double num1= scanner.nextDouble();


        System.out.print("Enter number 2: ");
        double num2= scanner.nextDouble();

        System.out.println("What do you want to do?");
        String options= scanner.nextLine();

        System.out.print("Click on M to Multiply: ");
        String answer= scanner.nextLine();
        System.out.println("Preparing to do maths.....");








    }
}
