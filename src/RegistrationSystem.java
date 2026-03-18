import java.util.Scanner;


class PasswordManager {
    private String password;

    // Checks if the password meets basic security criteria
    public boolean isValid(String password) {
        if (password.length() < 8) {
            System.out.println("Error: Password must be at least 8 characters long.");
            return false;
        }
        if (!password.matches(".*[0-9].*")) {
            System.out.println("Error: Password must contain at least one number.");
            return false;
        }
        return true;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return this.password;
    }
}

public class RegistrationSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PasswordManager pm = new PasswordManager();

        System.out.println("--- Account Registration -----");
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();

        boolean passwordAccepted = false;

        while (!passwordAccepted) {
            System.out.print("Enter Password: ");
            String inputPassword = scanner.nextLine();

            if (pm.isValid(inputPassword)) {
                pm.setPassword(inputPassword);
                passwordAccepted = true;
                System.out.println("\nRegistration Successful for: " + username);
            } else {
                System.out.println("Please try again.\n");
            }
        }

        scanner.close();
    }
}