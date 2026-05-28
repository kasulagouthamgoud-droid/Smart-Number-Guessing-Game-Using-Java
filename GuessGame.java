import java.util.Random;
import java.util.Scanner;

class GuessGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int number;
        int guess;
        int attempts = 0;

        System.out.println("===== NUMBER GUESSING GAME =====");

        // Difficulty Selection
        System.out.println("Choose Difficulty:");
        System.out.println("1. Easy (1-50)");
        System.out.println("2. Medium (1-100)");
        System.out.println("3. Hard (1-500)");

        int choice = sc.nextInt();

        // Generate Random Number
        if(choice == 1) {
            number = rand.nextInt(50) + 1;
        }
        else if(choice == 2) {
            number = rand.nextInt(100) + 1;
        }
        else {
            number = rand.nextInt(500) + 1;
        }

        System.out.println("Game Started!");
        System.out.println("Guess the number:");

        // Game Loop
        while(true) {

            guess = sc.nextInt();
            attempts++;

            if(guess > number) {
                System.out.println("Too High!");
            }
            else if(guess < number) {
                System.out.println("Too Low!");
            }
            else {
                System.out.println("Correct Number!");
                System.out.println("Attempts: " + attempts);

                // Score
                int score = 100 - (attempts * 5);

                if(score < 0) {
                    score = 0;
                }

                System.out.println("Score: " + score);
                break;
            }
        }

        sc.close();
    }
}