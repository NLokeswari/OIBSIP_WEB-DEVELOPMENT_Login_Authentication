
import java.sql.*;
import java.util.Scanner;

public class AuthSystem {

    static Scanner sc = new Scanner(System.in);

    public static void register() {

        try (Connection conn = DBConnection.getConnection()) {

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            String checkQuery = "SELECT * FROM users WHERE username=?";

            PreparedStatement checkStmt = conn.prepareStatement(checkQuery);

            checkStmt.setString(1, username);

            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                System.out.println("Username already exists!");
                return;
            }

            String insertQuery = "INSERT INTO users(username,password) VALUES(?,?)";

            PreparedStatement insertStmt = conn.prepareStatement(insertQuery);

            insertStmt.setString(1, username);
            insertStmt.setString(2, password);

            int rows = insertStmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Registration Successful!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void login() {

        try (Connection conn = DBConnection.getConnection()) {

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            String query = "SELECT * FROM users WHERE username=?";

            PreparedStatement stmt = conn.prepareStatement(query);

            stmt.setString(1, username);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                String dbPassword = rs.getString("password");

                if (password.equals(dbPassword)) {

                    System.out.println("\nLogin Successful!");
                    securedPage(username);

                } else {
                    System.out.println("Invalid Password!");
                }

            } else {
                System.out.println("User Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void securedPage(String username) {

        System.out.println("\n===== SECURED PAGE =====");
        System.out.println("Welcome " + username);
        System.out.println("Only logged-in users can access this page.");
        System.out.println("========================\n");
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== LOGIN SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Choose Option: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    register();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    System.out.println("Goodbye!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}