package com.pluralsight;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner ( System.in);

        System.out.print("Enter the first number:");
        int firstNumber = keyboard.nextInt();
        keyboard.nextLine(); //consuming CRLF

        System.out.print("Enter the second number:");
        int secondNumber = keyboard.nextInt();
        keyboard.nextLine(); //consuming CRLF

        System.out.println("Possible calculations: \n (A)dd \n (S)ubtract \n (M)ultiply \n (D)ivide");
        System.out.println("Please select an option: \n");
        String option = keyboard.next();

        //System.out.println(firstNumber +" *"+ secondNumber+ "=" (firstNumber * secondNumber));
        System.out.printf("%d * %d = %d", firstNumber,secondNumber,(firstNumber * secondNumber));



    }
}
