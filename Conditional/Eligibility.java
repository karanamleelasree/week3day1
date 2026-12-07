package Conditional;

import java.util.Scanner;

public class Eligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks:");
        double marks = sc.nextDouble();
        System.out.println("Enter attendence percentage:");
        double attendence=sc.nextDouble();
        System.out.println("Enter family income:");
        double income=sc.nextDouble();
        if(marks<=0&&attendence<=0&&income<=0){
            System.out.println("invalid input!");
        }
        else if(marks >= 35.666 && attendence >= 75.66 && income <= 800000.00){
            System.out.println("student is eligible for scolarship");
        }
        else {
            System.out.println("Student is not eligible for scholarship");
            if(attendence<75){
                System.out.println("attendence percent is not satisfied");
            }
            if(marks<35){
                System.out.println("marks are not satisfied.");
            }
            if(income>800000){
                System.out.println("the income is not satisfied..");
            }
        }
        sc.close();

    }
}
