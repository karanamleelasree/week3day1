package Loops;


import java.util.Scanner;

public class DecimalToBinary {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive decimal number: ");
        int num = sc.nextInt();

        if (num < 0) {

            System.out.println("Please enter a positive number!");

        }
        else if (num == 0) {

            System.out.println("Binary equivalent: 0");

        }
        else {

            int temp = num;
            long binary = 0;
            int place = 1;

            while (temp > 0) {

                int remainder = temp % 2;

                binary = binary + remainder * place;

                place = place * 10;

                temp = temp / 2;
            }

            System.out.println("Binary equivalent: " + binary);
        }

        sc.close();
    }
}
