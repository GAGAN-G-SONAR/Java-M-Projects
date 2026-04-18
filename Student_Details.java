import java.io.*;
import java.util.*;

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toFileString() {
        return id + "," + name;
    }
}

public class StudentManager {
    static final String FILE = "students.txt";
    static Scanner sc = new Scanner(System.in);

    // ADD STUDENT
    public static void addStudent() {
        try {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            FileWriter fw = new FileWriter(FILE, true);
            fw.write(id + "," + name + "\n");
            fw.close();

            System.out.println("Student added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding student.");
        }
    }

    // VIEW STUDENTS
    public static void viewStudents() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE));
            String line;

            System.out.println("\n--- Student List ---");
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("ID: " + data[0] + ", Name: " + data[1]);
            }
            br.close();
        } catch (Exception e) {
            System.out.println("No records found.");
        }
    }

    // SEARCH STUDENT
    public static void searchStudent() {
        try {
            System.out.print("Enter ID to search: ");
            int searchId = sc.nextInt();

            BufferedReader br = new BufferedReader(new FileReader(FILE));
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (Integer.parseInt(data[0]) == searchId) {
                    System.out.println("Found: ID=" + data[0] + ", Name=" + data[1]);
                    found = true;
                    break;
                }
            }
            br.close();

            if (!found) System.out.println("Student not found.");
        } catch (Exception e) {
            System.out.println("Error searching.");
        }
    }

    // DELETE STUDENT
    public static void deleteStudent() {
        try {
            System.out.print("Enter ID to delete: ");
            int deleteId = sc.nextInt();

            File inputFile = new File(FILE);
            File tempFile = new File("temp.txt");

            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (Integer.parseInt(data[0]) != deleteId) {
                    bw.write(line + "\n");
                } else {
                    found = true;
                }
            }

            br.close();
            bw.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);

            if (found) System.out.println("Deleted successfully!");
            else System.out.println("Student not found.");

        } catch (Exception e) {
            System.out.println("Error deleting.");
        }
    }

    // UPDATE STUDENT
    public static void updateStudent() {
        try {
            System.out.print("Enter ID to update: ");
            int updateId = sc.nextInt();
            sc.nextLine();

            File inputFile = new File(FILE);
            File tempFile = new File("temp.txt");

            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (Integer.parseInt(data[0]) == updateId) {
                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();
                    bw.write(updateId + "," + newName + "\n");
                    found = true;
                } else {
                    bw.write(line + "\n");
                }
            }

            br.close();
            bw.close();

            inputFile.delete();
            tempFile.renameTo(inputFile);

            if (found) System.out.println("Updated successfully!");
            else System.out.println("Student not found.");

        } catch (Exception e) {
            System.out.println("Error updating.");
        }
    }

    // MENU
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Update Student");
            System.out.println("6. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(); break;
                case 4: deleteStudent(); break;
                case 5: updateStudent(); break;
                case 6: System.exit(0);
                default: System.out.println("Invalid choice");
            }
        }
    }
}