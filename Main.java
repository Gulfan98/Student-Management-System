import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
           if (!sc.hasNextInt()) {
            System.out.println("Please enter a number.");
            sc.nextLine();
            continue;
        }
        choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    
                    System.out.print("Enter course: ");
                    String course = sc.nextLine();
                    
                    try (java.sql.Connection con = Database.connect();
                     java.sql.PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO students (name, course) VALUES (?, ?)")) {

                            ps.setString(1, name);
                            ps.setString(2, course);
                            ps.executeUpdate();

                            System.out.println("Student added successfully!");
                        } catch (java.sql.SQLException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;
                case 2:
                    try (java.sql.Connection con = Database.connect();
                     java.sql.Statement stmt = con.createStatement();
                      java.sql.ResultSet rs = stmt.executeQuery(
                         "SELECT * FROM students")) {

                            System.out.println("\n--- Student Details ---");

                            while (rs.next()) {
                                System.out.println("ID: " + rs.getInt("id"));
                                System.out.println("Name: " + rs.getString("name"));
                                System.out.println("Course: " + rs.getString("course"));
                                System.out.println("--------------------");
                            }

                        } catch (java.sql.SQLException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;
                case 3:
                    System.out.print("Enter student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter new course: ");
                    String newCourse = sc.nextLine();

                    try (java.sql.Connection con = Database.connect();
                     java.sql.PreparedStatement ps = con.prepareStatement(
                         "UPDATE students SET name=?, course=? WHERE id=?")) {


                            ps.setString(1, newName);
                            ps.setString(2, newCourse);
                            ps.setInt(3, id);

                            int rows = ps.executeUpdate();

                            if (rows > 0) {
                                System.out.println("Student updated successfully!");
                            } else {
                                System.out.println("Student not found!");
                            }

                        } catch (java.sql.SQLException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;
                case 4:
                    System.out.print("Enter student ID to delete: ");
                    int deleteId = sc.nextInt();

                    try (java.sql.Connection con = Database.connect();
                     java.sql.PreparedStatement ps = con.prepareStatement(
                         "DELETE FROM students WHERE id=?")) {

                            ps.setInt(1, deleteId);
                            int rows = ps.executeUpdate();

                            if (rows > 0) {
                                System.out.println("Student deleted successfully!");
                            } else {
                                System.out.println("Student not found!");
                            }
                        } catch (java.sql.SQLException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                        break;
                case 5:
                    System.out.println("Program Closed");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 5);

        sc.close();
    }
}