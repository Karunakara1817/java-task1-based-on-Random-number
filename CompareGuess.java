import java.util.Random;
import java.util.Scanner;

public class CompareGuess {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int number = random.nextInt(100) + 1;

        System.out.print("Enter your guess: ");
        int guess = sc.nextInt();

        if (guess == number) {
            System.out.println("Correct Guess!");
        } else if (guess > number) {
            System.out.println("Too High!");
        } else {
            System.out.println("Too Low!");
        }

        System.out.println("Random Number was: " + number);

        sc.close();
    }
}