package basic;

import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int minbalance = 1000;
        System.out.println("Enter account balance:");
        double b =sc.nextDouble();
        System.out.println("Enter withdrawal:");
        double w =sc.nextDouble();
        if(w<=0){
            System.out.println("Withdrwal not possible:");
        }
        else if(w>b){
            System.out.println("Insuffient funds!!");
        }  
        else if(b-w<minbalance){
            System.out.println("Minimum balance of 1000 must be maintained!!!");
        }
        else{

        }
    }
}
