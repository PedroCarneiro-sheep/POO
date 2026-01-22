package application;

import entities.Student;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Student student = new Student();

        System.out.println("Enter your name: ");
        student.name = sc.nextLine();
        System.out.println("Enter first note: ");
        student.n1 = sc.nextDouble();
        System.out.println("Enter second note: ");
        student.n2 = sc.nextDouble();
        System.out.println("Enter third note: ");
        student.n3 = sc.nextDouble();

        System.out.printf("Final grade = %.2f\n", student.finalGrade());

        if (student.finalGrade() < 60.0) {
            System.out.println("Failed");
            System.out.printf("Missing %.2f points", student.missingPoints());
        } else {
            System.out.println("Pass");
        }

    }
}
