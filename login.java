import java.io.*;
import java.util.HashMap;
import java.util.Scanner;

public class login {
    static HashMap<String, student1> studentMap = new HashMap<>();

    public static void initialize() {
        studentMap.put("prince", new student1("prince", "prince1234", 0, 0, 0, 0));
        studentMap.put("raj", new student1("raj", "raj1234", 0, 0, 0, 0));
        studentMap.put("meet", new student1("meet", "meet1234", 0, 0, 0, 0));
    }

    public static student1 authenticate(String username, String password) {
        student1 s = studentMap.get(username);
        if (s != null && s.password.equals(password)) {
            return s;
        }
        return null;
    }

    public static void addStudent(String username, String password) {
        if (studentMap.containsKey(username)) {
            System.out.println("Student already exists.");
        } else {
            studentMap.put(username, new student1(username, password, 0, 0, 0, 0));
            System.out.println("Student added successfully!");
        }
    }

    public static void displayStudents() {
        System.out.println("=== Registered Students ===");
        for (String key : studentMap.keySet()) {
            System.out.println("- " + key);
        }
    }

    public static student1 getStudent(String username) {
        return studentMap.get(username);
    }

    public static void saveData() {
        try (PrintWriter pw = new PrintWriter("students.txt")) {
            for (student1 s : studentMap.values()) {
                pw.println(s.username + "," + s.password + "," + s.javaMarks + "," + s.dbmsMarks + "," +
                        s.networkingMarks + "," + s.webMarks);
            }
            System.out.println("Data saved successfully.");
        } catch (Exception e) {
            System.out.println("Error saving data.");
        }
    }

    public static void loadData() {
        try (Scanner fileScanner = new Scanner(new File("students.txt"))) {
            while (fileScanner.hasNextLine()) {
                String[] data = fileScanner.nextLine().split(",");
                studentMap.put(data[0], new student1(
                        data[0], data[1],
                        Integer.parseInt(data[2]),
                        Integer.parseInt(data[3]),
                        Integer.parseInt(data[4]),
                        Integer.parseInt(data[5])));
            }
            System.out.println("Data loaded successfully.");
        } catch (Exception e) {
            System.out.println("Error loading data.");
        }
    }
}
