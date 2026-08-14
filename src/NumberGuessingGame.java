import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String playAgain;
        do {
            Random random = new Random();
            int target = random.nextInt(100) + 1;
            int attempts = 0;
            int number = 0;
            while(number!=target) {
                try {
                    System.out.println("Enter a number: ");
                    number = scanner.nextInt();
                }catch(InputMismatchException e) {
                    System.out.println("That's not a valid number. Try again.");
                    scanner.next();
                    continue;
                }
                attempts++;

                if (number == target) {
                    System.out.println("Correct!");
                } else if (number > target) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("Too low!");
                }

            }
            System.out.println("You won! You guessed the number. It took " + attempts + " attempts.");
            System.out.println("Play Again? (Y/N)");
            playAgain = scanner.next();


        }while(playAgain.equalsIgnoreCase("Y"));
        System.out.println("Thanks for playing!");
    }
}

