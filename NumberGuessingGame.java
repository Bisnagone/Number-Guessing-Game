import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args){
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess = 0;
        int number;
        int attempts = 0;
        int min = 1;
        int max = 100;

        System.out.println("Number Guessing Game");
        System.out.printf("Guess a number between %d-%d\n", min, max);
        number = random.nextInt(min, max + 1);

        do{
            System.out.print("Guess a number: ");
            guess = scanner.nextInt();
            attempts++;

            if(guess < min || guess > max){
                System.out.printf("The number is between %d and %d! Try again\n", min, max);
            }
            else if(guess < number){
                System.out.println("TOO LOW! Try again");
            }
            else if (guess > number){
                System.out.println("TOO HIGH! Try again");
            }
            else{
                System.out.println("RIGHT NUMBER! You won!");
            }
        }while(guess != number);

        System.out.println("Attempts: " + attempts);

    }
}
