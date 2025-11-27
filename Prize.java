//Written by Sean Tokarev
import java.util.*;
import java.io.*;
public class Prize {
	private int price;
	private String name;
	
	public Prize() //Default constructor
	{
		price = 0;
		name = "";
	}

	public Prize(String name, int price) //Overloaded constructor
	{
		this.price = price;
		this.name = name;
	}
	
	public String getName() //Getting the name
	{
		return name;
	}
	
	public int getPrice() //Getting the price
	{
		return price;
	}
	
	public String toString()
	{
		return name;	//We're not adding the price because you're supposed to guess it 
	}
}
