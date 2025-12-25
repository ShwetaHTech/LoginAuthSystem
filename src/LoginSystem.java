import java.io.*;
import java.util.*;

public class LoginSystem {

    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "users.txt";

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n Simple Login Authentication System ");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();  // to clear buffer

            switch (choice) {
                case 1 -> registerUser();
                case 2 -> loginUser();
                case 3 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // ============================ REGISTER ============================
    public static void registerUser() {
        System.out.print("Enter new username: ");
        String username = sc.nextLine();

        System.out.print("Enter new password: ");
        String password = sc.nextLine();

        try (FileWriter fw = new FileWriter(FILE_NAME, true)) {
            fw.write(username + "," + password + "\n");
            System.out.println("Registration successful!");
        } catch (IOException e) {
            System.out.println("Error occurred during registration.");
        }
    }

    // ============================= LOGIN ==============================
    public static void loginUser() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        boolean loggedIn = false;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data[0].equals(username) && data[1].equals(password)) {
                    loggedIn = true;
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading user file.");
        }

        if (loggedIn) {
            System.out.println("\nLogin successful!");
            securePage(username);
        } else {
            System.out.println("Invalid username or password.");
        }
    }

    // ======================== SECURED PAGE ============================
    public static void securePage(String username) {
        System.out.println("\n SECURED PAGE ");
        System.out.println("Welcome, " + username + "!");
        System.out.println("You have successfully accessed the secured page.");
        System.out.println("                 \n");
    }
}
