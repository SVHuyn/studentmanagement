import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add\n2. Edit\n3. Delete\n4. Search\n5. Display All\n6. Sort by Marks\n0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt(); sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> manager.inputStudent();
                case 2 -> manager.editStudent();
                case 3 -> manager.deleteStudent();
                case 4 -> manager.searchStudent();
                case 5 -> manager.displayAllStudents();
                case 6 -> manager.sortStudentsByMarks();
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }
}