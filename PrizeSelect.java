//Written by Sean Tokarev
import java.util.*;
import java.io.*;
import java.util.Random;
public class PrizeSelect {
	private static boolean isLineValid(String line) //Makes sure each line of the file is valid
	{
		String[] parts = line.split("\t");
		if(parts.length != 2)
		{
			return false;
		}
		try
		{
			Integer.parseInt(parts[1]);
		}
		catch(NumberFormatException e)
		{
			return false;
		}
		return true;
	}
	private static Prize makePrize(String line) //Separates the name and price on each line of the file
	{
		Prize blank = new Prize();
		//Checking just in case
		if(!isLineValid(line))
		{
			return blank;
		}
		String[] parts = line.split("\t");
		int price = Integer.parseInt(parts[1]);
		Prize prize = new Prize(parts[0], price);
		return prize;
	}
	
	public static Prize[] readFile(String fileName) //Goes through the file
	{
		try
		{
			Scanner fileScanner = new Scanner(new File(fileName));
			int wordCount = 0;
			while(fileScanner.hasNextLine())
			{
				String line = fileScanner.nextLine();
				if(isLineValid(line))
				{
					wordCount++;
				}
			}
			if(wordCount <= 0)
				return null;
			Prize[] retArr = new Prize[wordCount];
			fileScanner.close();
			fileScanner = new Scanner(new File(fileName));
			for(int i=0;i<retArr.length;i++)
			{
				if(!fileScanner.hasNextLine())
					break;
				String line = fileScanner.nextLine();
				retArr[i] = makePrize(line);
			}
			return retArr;
		}
		catch(IOException e)
		{
			System.out.println(e);
		}
		catch(Exception e)
		{
			System.out.println(e);
		}
		return null;
	}

	
	public static Prize[] selectPrizes (Prize[] selection) //Picks 5 random prizes from the list, and makes sure they're all unique
	{
		Random random = new Random();
		if(selection.length <= 5)
		{
			return selection.clone();
		}
		Prize[] result = new Prize[5];
		int numberOfPickedItems = 0;
		while (numberOfPickedItems < 5)
		{
			int pickedPrize = random.nextInt(selection.length); 
			Prize selected = selection[pickedPrize];
			boolean foundDuplicate = false;
			for(int i = 0; i < numberOfPickedItems; i++)
			{
				if(selected.getName().equals(result[i].getName()) && selected.getPrice() == result[i].getPrice())
				{
					foundDuplicate = true;
					break;
				}
			}
			if(!foundDuplicate)
			{
				result[numberOfPickedItems] = selected;
				numberOfPickedItems++;
			}
		}
		return result;
	}
	public static void printPrizes(Prize[] prizes)
	{
		for(int i = 0; i < prizes.length; i++)
		{
			System.out.println(prizes[i]);
		}
	}
	public static void checkGuess(Prize[] selectedPrizes, int guess)
	{
		int totalPrice = 0;
		for(int i = 0; i < selectedPrizes.length; i++)
		{
			totalPrice += selectedPrizes[i].getPrice();
		}
		System.out.println("The total cost was " + totalPrice);
		if(guess <= totalPrice && guess >= totalPrice - 1300)
		{
			System.out.println("You win!!!");
		}
		else if(guess < totalPrice && guess < totalPrice - 1300)
		{
			System.out.println("Your guess was close, but not close enough. You lose.");
		}
		else
		{
			System.out.println("Your guess was over. You lose");
		}
	}
}
