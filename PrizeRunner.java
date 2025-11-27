//Written by Sean Tokarev
import java.util.*;
public class PrizeRunner extends PrizeSelect{
	public static void main(String[] args) {
		int guess = 0; //Keeps track of what the user guesses
		String desire = ""; //This depends on what the answer is 
		boolean willingness = true; //Tracks whether the user is done playing or not
		final String FILE_NAME = "./prizeList.txt";
		Prize[] prizes = readFile(FILE_NAME);
		Prize[] selectedPrizes = selectPrizes(prizes);
		Scanner scan = new Scanner(System.in);
		System.out.println("Welcome to the showcase show down!");
		while(willingness)
		{
			System.out.println("Your prizes are:" );
			printPrizes(selectedPrizes); //Prints out 5 random prizes
			System.out.println("You must guess the total cost of the prizes without going over and within $1,300 of its actual price");
			System.out.println("Enter your guess");
			guess = scan.nextInt();
			scan.nextLine(); //Does this to allow the user to say whether or not they want to keep plaaying
			checkGuess(selectedPrizes, guess);
			System.out.println("Would you like to quit? Enter \"yes\" to quit");
			desire = scan.nextLine();
			if(desire.equals("yes"))
			{
				willingness = false;
			}
		}
		System.out.println("Goodbye!");
	}
}