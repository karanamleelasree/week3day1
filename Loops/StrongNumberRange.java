package Loops;


import java.util.Scanner;

public class StrongNumberRange {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        System.out.println("Strong numbers between "
                           + start + " and " + end + ":");

        for (int num = start; num <= end; num++) {

            int temp = num;
            int sum = 0;

            while (temp > 0) {

                int digit = temp % 10;

                int fact = 1;

                for (int i = 1; i <= digit; i++) {
                    fact = fact * i;
                }

                sum = sum + fact;

                temp = temp / 10;
            }

            if (num >= 0 && sum == num) {
                System.out.println(num);
            }
        }

        sc.close();
    }
}
