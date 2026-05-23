import java.util.Random;
import java.util.Scanner;

public class LimitedAttempts {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int number = random.nextInt(100) + 1;

        int attempts = 5;
        int guess;

        for (int i = 1; i <= attempts; i++) {

            System.out.print("Enter your guess: ");
            guess = sc.nextInt();

            if (guess == number) {
                System.out.println("Correct Guess!");
                break;
            } else if (guess > number) {
                System.out.println("Too High!");
            } else {
                System.out.println("Too Low!");
            }

            System.out.println("Remaining Attempts: " + (attempts - i));
        }

        System.out.println("Correct Number: " + number);

        sc.close();
    }
}