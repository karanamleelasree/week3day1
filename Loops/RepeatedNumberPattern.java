package Loops;


import java.util.Scanner;

public class RepeatedNumberPattern {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String num = sc.next();

        // Validate input
        if (!num.matches("[0-9]+")) {

            System.out.println("Please enter a valid positive number!");

        }
        else {

            // Outer loop for each digit
            for (int i = 0; i < num.length(); i++) {

                int digit = num.charAt(i) - '0';

                // Inner loop to repeat the digit
                for (int j = 1; j <= i + 1; j++) {

                    System.out.print(digit);
                }

                System.out.println();
            }
        }

        sc.close();
    }
}
