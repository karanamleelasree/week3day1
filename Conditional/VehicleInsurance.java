package Conditional;


import java.util.Scanner;

public class VehicleInsurance {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String vehicleType;
        int age, engineCC;
        double premium = 0;
        double ageCharge = 0;
        double engineCharge = 0;

        // Accept vehicle details
        System.out.print("Enter vehicle type (Bike/Car/Truck): ");
        vehicleType = sc.next();

        System.out.print("Enter vehicle age (years): ");
        age = sc.nextInt();

        System.out.print("Enter engine capacity (CC): ");
        engineCC = sc.nextInt();

        // Validate inputs
        if (age < 0 || engineCC <= 0) {

            System.out.println("Invalid vehicle details!");

        }
        else {

            // Calculate base premium
            if (vehicleType.equalsIgnoreCase("Bike")) {

                premium = 2000;

                if (engineCC > 150) {
                    engineCharge = 1000;
                }

            }
            else if (vehicleType.equalsIgnoreCase("Car")) {

                premium = 5000;

                if (engineCC > 1500) {
                    engineCharge = 2000;
                }

            }
            else if (vehicleType.equalsIgnoreCase("Truck")) {

                premium = 10000;

                if (engineCC > 3000) {
                    engineCharge = 5000;
                }

            }
            else {

                System.out.println("Invalid vehicle type!");
                sc.close();
                return;
            }

            // Calculate age-based charge
            if (age > 10) {
                ageCharge = premium * 0.20;
            }
            else if (age >= 5) {
                ageCharge = premium * 0.10;
            }

            // Calculate final premium
            double totalPremium = premium + ageCharge + engineCharge;

            // Display result
            System.out.println("\n----- INSURANCE DETAILS -----");
            System.out.println("Vehicle Type: " + vehicleType);
            System.out.println("Vehicle Age: " + age + " years");
            System.out.println("Engine Capacity: " + engineCC + " CC");

            System.out.println("Base Premium: ₹" + premium);
            System.out.println("Age Charge: ₹" + ageCharge);
            System.out.println("Engine Charge: ₹" + engineCharge);

            System.out.println("Final Insurance Premium: ₹" + totalPremium);
        }

        sc.close();
    }
}
