import java.util.Scanner;

public class Studentpanel {
    static Scanner sc = new Scanner(System.in);

    public static void run(student1 student) {
        while (true) {
            System.out.println("\n===== Student Panel =====");
            System.out.println("Welcome, " + student.username);
            System.out.println("1. View Marks");
            System.out.println("2. View Percentage");
            System.out.println("3. Exit");

            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    if (student.getTotal() == 1) {
                        System.out.println("Marks not entered yet. Please contact the admin.");
                    } else {
                        System.out.println("\n===== Marks Details =====");
                        System.out.println(
                                "Java: " + student.javaMarks + " (" + student.getGrade(student.javaMarks) + ")");
                        System.out.println(
                                "DBMS: " + student.dbmsMarks + " (" + student.getGrade(student.dbmsMarks) + ")");
                        System.out.println("Networking: " + student.networkingMarks + " ("
                                + student.getGrade(student.networkingMarks) + ")");
                        System.out.println("Web Development: " + student.webMarks + " ("
                                + student.getGrade(student.webMarks) + ")");
                        System.out.println("Total: " + student.getTotal() + "/400");
                    }
                    break;

                case 2:
                    if (student.getTotal() == 0) {
                        System.out.println("Marks not entered yet.");
                    } else {
                        System.out.printf("Percentage: %.2f%%\n", student.getPercentage());
                    }
                    break;

                case 3:
                    System.out.println("Exiting Student Panel...");
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
