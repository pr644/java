import java.util.Scanner;

public class Adminpanel {
    static Scanner sc = new Scanner(System.in);

    public static void run() {
        while (true) {
            System.out.println("\n===== Admin Panel =====");
            System.out.println("1. View Students");
            System.out.println("2. Add New Student");
            System.out.println("3. Edit Student Marks");
            System.out.println("4. View Topper");
            System.out.println("5. Filter Students > 80%");
            System.out.println("6. Save Data");
            System.out.println("7. Load Data");
            System.out.println("8. Exit");

            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    login.displayStudents();
                    break;

                case 2:
                    System.out.print("Enter username: ");
                    String user = sc.nextLine();
                    System.out.print("Enter password: ");
                    String pass = sc.nextLine();
                    login.addStudent(user, pass);
                    break;

                case 3:
                    System.out.print("Enter username to edit marks: ");
                    String editUser = sc.nextLine();
                    student1 stu = login.getStudent(editUser);
                    if (stu != null) {
                        System.out.print("Java marks: ");
                        stu.javaMarks = sc.nextInt();
                        System.out.print("DBMS marks: ");
                        stu.dbmsMarks = sc.nextInt();
                        System.out.print("Networking marks: ");
                        stu.networkingMarks = sc.nextInt();
                        System.out.print("Web Dev marks: ");
                        stu.webMarks = sc.nextInt();
                        System.out.println("Marks updated.");
                        sc.nextLine(); // consume newline
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    student1 topper = null;
                    for (student1 s : login.studentMap.values()) {
                        if (topper == null || s.getTotal() > topper.getTotal()) {
                            topper = s;
                        }
                    }
                    if (topper != null) {
                        System.out.println("Topper: " + topper.username + " - " + topper.getTotal() + " marks, "
                                + topper.getPercentage() + "%");
                    } else {
                        System.out.println("No students found.");
                    }
                    break;

                case 5:
                    System.out.println("Students with > 80%:");
                    for (student1 s : login.studentMap.values()) {
                        if (s.getPercentage() > 80) {
                            System.out.println("- " + s.username + ": " + s.getPercentage() + "%");
                        }
                    }
                    break;

                case 6:
                    login.saveData();
                    break;

                case 7:
                    login.loadData();
                    break;

                case 8:
                    System.out.println("Exiting Admin Panel...");
                    return;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
