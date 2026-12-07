package Conditional;


import java.util.Scanner;

public class DeliveryCharge {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double orderAmount, distance;
        double deliveryCharge = 0;
        double extraCharge = 0;

        String membership;

        // Accept customer details
        System.out.print("Enter order amount: ₹");
        orderAmount = sc.nextDouble();

        System.out.print("Enter delivery distance (km): ");
        distance = sc.nextDouble();

        System.out.print("Are you a Prime member? (yes/no): ");
        membership = sc.next();

        // Validate inputs
        if (orderAmount < 0 || distance < 0 ||
            (!membership.equalsIgnoreCase("yes") &&
             !membership.equalsIgnoreCase("no"))) {

            System.out.println("Invalid input!");

        }
        else {

            // Calculate base delivery charge
            if (orderAmount >= 1000) {
                deliveryCharge = 0;
            }
            else {
                deliveryCharge = 50;
            }

            // Additional distance charge
            if (distance > 10 && deliveryCharge > 0) {
                extraCharge = (distance - 10) * 10;
                deliveryCharge += extraCharge;
            }

            // Prime membership discount
            if (membership.equalsIgnoreCase("yes")) {
                deliveryCharge = deliveryCharge * 0.50;
            }

            // Display final bill
            System.out.println("\n----- DELIVERY DETAILS -----");
            System.out.println("Order Amount: ₹" + orderAmount);
            System.out.println("Delivery Distance: " + distance + " km");
            System.out.println("Membership: " + membership);
            System.out.println("Delivery Charge: ₹" + deliveryCharge);
        }

        sc.close();
    }
}
