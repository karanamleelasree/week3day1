package basic;

import java.util.Scanner;

public class Employee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter monthly salary:");
        int s = sc.nextInt();
        System.out.println("Enter total working days:");
        int d =sc.nextInt();
        System.out.println("Enter working days:");
        int w =sc.nextInt();
        double total=s/d;
        System.out.println("the total salary for a day :"+total);
        double salary=total*w;
        System.out.println("the total salary:"+salary);
    }
}
