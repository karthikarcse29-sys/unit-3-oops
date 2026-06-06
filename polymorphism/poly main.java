import java.util.*;

public class Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDetails student;

        System.out.println("Menu");
        System.out.println("1. UG Student");
        System.out.println("2. PG Student");

        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            student = new UGStudent();
        } else if (choice == 2) {
            student = new PGStudent();
        } else {
            System.out.println("Invalid Choice");
            sc.close();
            return;
        }

        System.out.println("Enter Student Name:");
        student.name = sc.nextLine();

        System.out.println("Enter Marks:");
        student.marks = sc.nextInt();

        student.calculateResult();

        sc.close();
    }
}