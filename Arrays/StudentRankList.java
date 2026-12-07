package Arrays;


import java.util.Scanner;

public class StudentRankList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of students");
            return;
        }

        int[] marks = new int[n];
        int[] rank = new int[n];

        // Accept marks
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of student " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        // Calculate ranks
        for (int i = 0; i < n; i++) {
            rank[i] = 1;

            for (int j = 0; j < n; j++) {
                if (marks[j] > marks[i]) {
                    rank[i]++;
                }
            }
        }

        // Display ranks
        System.out.println("\nStudent\tMarks\tRank");

        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + "\t" + marks[i] + "\t" + rank[i]);
        }

        // Display top three students
        System.out.println("\nTop Three Students:");

        for (int r = 1; r <= 3 && r <= n; r++) {
            for (int i = 0; i < n; i++) {
                if (rank[i] == r) {
                    System.out.println(
                        "Student " + (i + 1) + " - " + marks[i] + " marks"
                    );
                }
            }
        }

        sc.close();
    }
}
