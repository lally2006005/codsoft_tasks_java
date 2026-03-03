import java.util.Scanner;
import java.util.Random;
public class Main 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
inttotalScore = 0;
        char playAgain;
        do 
        {
int number = rand.nextInt(100) + 1;  
int attempts = 5;
boolean guessed = false;

System.out.println("\nGuess the number between 1 and 100");
System.out.println("You have " + attempts + " attempts.");

            for (inti = 1; i<= attempts; i++) 
            {

System.out.print("Enter your guess: ");
int guess = sc.nextInt();

                if (guess == number) {
System.out.println("Correct! You guessed the number.");
totalScore += (attempts - i + 1); // score based on remaining attempts
                    guessed = true;
                    break;
                } 
                else if (guess > number) {
System.out.println("Too High!");
                } 
                else {
System.out.println("Too Low!");
                }

System.out.println("Attempts left: " + (attempts - i));
            }

            if (!guessed) {
System.out.println("You lost! The number was: " + number);
            }

System.out.println("Your current score: " + totalScore);

System.out.print("Do you want to play again? (y/n): ");
playAgain = sc.next().charAt(0);

        } while (playAgain == 'y' || playAgain == 'Y');

System.out.println("Final Score: " + totalScore);
System.out.println("Thank you for playing!");
    }
}
