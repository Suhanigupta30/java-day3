import java.util.Scanner;

public class updatedGuessgame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("===== WELCOME TO GUESS GAME =====");
            System.out.println("Choose Difficulty:");
            System.out.println("1. Easy (1-50)");
            System.out.println("2. Medium (1-100)");
            System.out.println("3. Hard (1-200)");
            int choice = sc.nextInt();
            int limit;
            if (choice == 1) {
                limit = 50;
            } else if (choice == 2) {
                limit = 100;
            } else {
                limit = 200;
            }
            int secret = (int) (Math.random() * limit) + 1;
            int guess = 0;
            int attempts = 0;
            int maxAttempts = 5;
            while (guess != secret && attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;
                if (guess < secret) {
                    System.out.println("Too low! Try a bigger number.");
                } else if (guess > secret) {
                    System.out.println("Too high! Try a smaller number.");
                } else {
                    System.out.println(" Correct Guess!");
                }
                System.out.println("Attempts left: " + (maxAttempts - attempts));
            }
            if (guess == secret) {
                System.out.println("🏆 You guessed correctly in " + attempts + " attempts!");
            } else {
                System.out.println("❌ Game Over!");
                System.out.println("The secret number was: " + secret);
            }
            System.out.print("Play again? (yes/no): ");
            String playAgain = sc.next();
            if (playAgain.equalsIgnoreCase("no")) {
                break;
            }
        }
        sc.close();
    }
}