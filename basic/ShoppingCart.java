package basic;
import java.util.Scanner;
public class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double subtotal = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.println("Enter price of product " + i + ":");
            double price = sc.nextDouble();
            System.out.println("Enter quantity of product " + i + ":");
            int quantity = sc.nextInt();
            subtotal += price * quantity;
        }
        double gst = subtotal * 0.18;
        double discount = 0;
        if (subtotal > 3000) {
            discount = subtotal * 0.05;
        }   
        double finalBill = subtotal + gst - discount;
        System.out.println("\n----- FINAL BILL -----");
        System.out.printf("Subtotal : ₹%.2f%n", subtotal);
        System.out.printf("GST (18%%): ₹%.2f%n", gst);
        System.out.printf("Discount : ₹%.2f%n", discount);
        System.out.printf("Final Bill: ₹%.2f%n", finalBill);
        sc.close();
    }
}
