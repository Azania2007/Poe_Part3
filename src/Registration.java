
    import java.util.Scanner;

    public class Registration {

        private String firstName;
        private String lastName;
        private String username;
        private String password;
        private Scanner scanner = new Scanner(System.in);

        public void registerUser() {
            System.out.println("\n--- Register ---");
            System.out.print("First name: ");
            firstName = scanner.nextLine().trim();

            System.out.print("Last name: ");
            lastName = scanner.nextLine().trim();

            System.out.print("Username: ");
            username = scanner.nextLine().trim();

            System.out.print("Password: ");
            password = scanner.nextLine().trim();

            if (!checkUserName(username)) {
                System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters before the underscore.");
                registerUser();
                return;
            }

            if (!checkPasswordComplexity(password)) {
                System.out.println("Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number, and a special character.");
                registerUser();
                return;
            }

            System.out.println("Username and password successfully captured.");
        }

        public boolean checkUserName(String username) {
            if (username == null || !username.contains("_")) return false;
            int underscoreIdx = username.indexOf("_");
            return underscoreIdx <= 5;
        }

        public boolean checkPasswordComplexity(String password) {
            if (password == null || password.length() < 8) return false;
            boolean hasUpper = false;
            boolean hasDigit = false;
            boolean hasSpecial = false;
            for (char c : password.toCharArray()) {
                if (Character.isUpperCase(c))          hasUpper = true;
                else if (Character.isDigit(c))         hasDigit = true;
                else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
            }
            return hasUpper && hasDigit && hasSpecial;
        }

        public String getFirstName() { return firstName; }
        public String getLastName()  { return lastName;  }
        public String getUsername()  { return username;  }
        public String getPassword()  { return password;  }
    }

