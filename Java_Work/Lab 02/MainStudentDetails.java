import java.util.Scanner;

class Student {
    String usn;
    String name;

    void acceptDetails(Scanner sc) {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();
        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    void displayDetails() {
        System.out.println("USN: " + usn + " | Name: " + name);
    }
}

public class MainStudentDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        Student s1 = new Student();
        Student s2 = new Student();
        
        System.out.println("-- Enter S1 Details --");
        s1.acceptDetails(sc);
        
        System.out.println("-- Enter S2 Details --");
        s2.acceptDetails(sc);
        
        System.out.println("\n-- Student Details --");
        s1.displayDetails();
        s2.displayDetails();
        
        sc.close();
    }
}
