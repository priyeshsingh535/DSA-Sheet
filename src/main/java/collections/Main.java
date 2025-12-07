package collections;
import java.util.*;

public class Main {
    private static SocialMediaPlatform platform = new SocialMediaPlatform();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            displayMenu();
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        registerUser();
                        break;
                    case 2:
                        uploadPost();
                        break;
                    case 3:
                        interactWithUser();
                        break;
                    case 4:
                        showFeed();
                        break;
                    case 5:
                        running = false;
                        System.out.println("Thank you for using the Social Media Platform!");
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n=== Social Media Platform ===");
        System.out.println("1. Register User");
        System.out.println("2. Upload Post");
        System.out.println("3. Follow/Unfollow User");
        System.out.println("4. Show Feed");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void registerUser() {
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine();
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();

        String result = platform.registerUser(userId, username);
        System.out.println(result);
    }

    private static void uploadPost() {
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine();
        System.out.print("Enter Post Content: ");
        String content = scanner.nextLine();

        String result = platform.uploadPost(userId, content);
        System.out.println(result);
    }

    private static void interactWithUser() {
        System.out.println("Select interaction type:");
        System.out.println("1. Follow");
        System.out.println("2. Unfollow");
        System.out.print("Enter choice (1 or 2): ");

        int choice = Integer.parseInt(scanner.nextLine());
        String interactionType = choice == 1 ? "FOLLOW" : "UNFOLLOW";

        System.out.print("Enter User ID who will " + interactionType.toLowerCase() + ": ");
        String userId1 = scanner.nextLine();
        System.out.print("Enter User ID to be " + interactionType.toLowerCase() + "ed: ");
        String userId2 = scanner.nextLine();

        String result = platform.interactWithUser(interactionType, userId1, userId2);
        System.out.println(result);
    }

    private static void showFeed() {
        System.out.print("Enter User ID to show feed: ");
        String userId = scanner.nextLine();

        List<String> feed = platform.showFeed(userId);
        System.out.println("\n=== User Feed ===");
        if (feed.isEmpty()) {
            System.out.println("No posts to show!");
        } else {
            feed.forEach(post -> {
                System.out.println(post);
                System.out.println("-----------------");
            });
        }
    }
}