package edu.monmouth.cs176.s1390803.mp2;
import java.util.ArrayList;

public class GroceryCart2 
{
	private ArrayList<GroceryItem> cart;
	
	public GroceryCart2()
	{
		cart = new ArrayList<>();
	}
	
	public void insert(GroceryItem item)
	{
		cart.add(item);
	}
	public void printRecipt()
	{
		double cost = 0.0;
		for(int i = 0; i < cart.size(); i++)
		{
			System.out.println(cart.get(i));
			cost += cart.get(i).getPrice();
		}
		System.out.printf("Total cost: $%.2f\n", cost);
	}
	public ArrayList<GroceryItem> listAbovePrice(double price)
	{
		ArrayList<GroceryItem> newCart = new ArrayList<>();
		for(int i = 0; i < cart.size(); i++)
		{
			if(cart.get(i).getPrice() > price)
			{
				newCart.add(cart.get(i));
			}
		}
		return newCart;
	}
}
