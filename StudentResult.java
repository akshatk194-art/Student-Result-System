import java.util.Scanner;

class Student {
    String name;
    int roll;
    int marks1, marks2, marks3;

    void input() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Roll No: ");
        roll = sc.nextInt();

        System.out.print("Enter Marks of 3 Subjects: ");
        marks1 = sc.nextInt();
        marks2 = sc.nextInt();
        marks3 = sc.nextInt();
			    }

    void calculate() {
        int total = marks1 + marks2 + marks3;
        double percentage = total / 3.0;

        System.out.println("\n--- Result ---");
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        System.out.println("Total: " + total);
        System.out.println("Percentage: " + percentage);

        if (percentage >= 40)
            System.out.println("Status: Pass");
        else
            System.out.println("Status: Fail");
    }
}

public class StudentResult {
    public static void main(String[] args) {
        Student s = new Student();
        s.input();
        s.calculate();
    }
}