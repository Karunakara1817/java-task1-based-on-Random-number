import java.util.Random;
import java.util.Scanner;

public class ScoreDisplay {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;

        int number = random.nextInt(100) + 1;
        int guess;
        int attempts = 0;

        do {

            System.out.print("Enter your guess: ");
            guess = sc.nextInt();

            attempts++;

            if (guess > number) {
                System.out.println("Too High!");
            } else if (guess < number) {
                System.out.println("Too Low!");
            }

        } while (guess != number);

        score = 100 - (attempts * 10);

        System.out.println("Correct Guess!");
        System.out.println("Your Score: " + score);

        sc.close();
    }
}