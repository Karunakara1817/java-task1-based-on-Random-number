import java.util.Scanner;

public class UserGuess {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your guess: ");
        int guess = sc.nextInt();

        System.out.println("Your Guess is: " + guess);

        sc.close();
    }
}