import java.util.Scanner;

public class student {
    public static void main(String[] args) {
        login.loadData();
        Scanner sc = new Scanner(System.in);
        // login.initialize(); // Preload some students
        System.out.println("===== Welcome to the Student Result System =====");
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (username.equals("admin") && password.equals("admin123")) {
            Adminpanel.run();
        } else {
            student1 stu = login.authenticate(username, password);
            if (stu != null) {
                Studentpanel.run(stu);
            } else {
                System.out.println("Invalid credentials. Try again.");
            }
        }
    }
}
