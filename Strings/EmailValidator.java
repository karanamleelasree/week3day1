package Strings;


import java.util.Scanner;

public class EmailValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email address: ");
        String email = sc.nextLine();

        boolean valid = true;

        // Check empty email and spaces
        if (email.isEmpty() || email.contains(" ")) {
            valid = false;
        }

        // Check exactly one @ symbol
        int at = email.indexOf('@');

        if (at <= 0 || at != email.lastIndexOf('@')) {
            valid = false;
        }

        if (valid) {
            // Extract username and domain
            String username = email.substring(0, at);
            String domain = email.substring(at + 1);

            // Check username
            if (username.isEmpty()) {
                valid = false;
            }

            // Check domain and extension
            int dot = domain.lastIndexOf('.');

            if (dot <= 0 || dot == domain.length() - 1) {
                valid = false;
            } else {
                String domainName = domain.substring(0, dot);
                String extension = domain.substring(dot + 1);

                if (domainName.isEmpty() || extension.length() < 2) {
                    valid = false;
                }
            }
        }

        if (valid) {
            System.out.println("Valid email address");
        } else {
            System.out.println("Invalid email address");
        }

        sc.close();
    }
}
