//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // ONE Login object used for everything
        Login login = new Login();
        Scanner scanner = new Scanner(System.in);

        // Registration
        System.out.print("First name: ");
        String fn = scanner.nextLine();
        System.out.print("Last name: ");
        String ln = scanner.nextLine();
        System.out.print("Username: ");
        String un = scanner.nextLine();
        System.out.print("Password: ");
        String pw = scanner.nextLine();
        System.out.println(login.registerUser(fn, ln, un, pw));

        // Login - same login object
        System.out.println("Please log in now");
        System.out.print("Enter your Username: ");
        String loginUser = scanner.nextLine();
        System.out.print("Enter your Password: ");
        String loginPass = scanner.nextLine();
        System.out.println(login.loginUser(loginUser, loginPass));

        if(login.isLoggedIn()){
            QuickChat.sendMessageFlow();

            // Initialize test data
            MessageManager.initializeData();

            boolean running = true;
            while (running) {
                System.out.println("\n--- Menu ---");
                System.out.println("1) Send Messages");
                System.out.println("2) Show recently sent messages");
                System.out.println("3) Quit");
                System.out.println("4) Stored Messages");
                System.out.print("Choose an option: ");

                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1" -> QuickChat.sendMessageFlow();
                    case "2" -> MessageManager.displayReport();
                    case "3" -> {
                        System.out.println("Goodbye!");
                        running = false;
                    }
                    case "4" -> {
                        System.out.println("\n--- Stored Messages Menu ---");
                        System.out.println("a) Display senders and recipients");
                        System.out.println("b) Display longest message");
                        System.out.println("c) Search by message ID");
                        System.out.println("d) Search by recipient");
                        System.out.println("e) Delete message by hash");
                        System.out.println("f) Display full report");
                        System.out.println("x)Back to main menu");
                        System.out.print("Choose: ");

                        String sub = scanner.nextLine().trim();
                        switch (sub) {
                            case "a" -> MessageManager.displaySendersRecipients();
                            case "b" -> MessageManager.displayLongestMessage();
                            case "c" -> {
                                System.out.print("Enter Message ID: ");
                                String id = scanner.nextLine();
                                MessageManager.searchByMessageID(id);
                            }
                            case "d" -> {
                                System.out.print("Enter recipient number: ");
                                String recipient = scanner.nextLine();
                                MessageManager.searchByRecipient(recipient);
                            }
                            case "e" -> {
                                System.out.print("Enter message hash to delete: ");
                                String hash = scanner.nextLine();
                                MessageManager.deleteByHash(hash);
                            }
                            case "f" -> MessageManager.displayReport();
                            default -> System.out.println("Invalid option.");
                        }
                    }
                    default -> System.out.println("Invalid option.");
                }
            }
        }
    }
        }


