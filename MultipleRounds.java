import java.util.Random;
import java.util.Scanner;

public class MultipleRounds {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String playAgain;

        do {

            int number = random.nextInt(100) + 1;
            int guess;

            do {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();

                if (guess > number) {
                    System.out.println("Too High!");
                } else if (guess < number) {
                    System.out.println("Too Low!");
                }

            } while (guess != number);

            System.out.println("Correct Guess!");

            System.out.print("Play Again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        sc.close();
    }
}