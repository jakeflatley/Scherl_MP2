package edu.monmouth.cs176.s1390803.mp2;

public class GroceryItem 
{
	private String name;
	private double price;
	
	public GroceryItem(String n, double p)
	{
		name = n;
		price = p;
	}
	
	public String getName()
	{
		return name;
	}
	public double getPrice()
	{
		return price;
	}
	public String toString()
	{
		return name + " | $" + price;
	}
}
