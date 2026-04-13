package edu.monmouth.cs176.s1390803.mp2;

public class GroceryCart1 
{
	private GroceryItem[] cart;
	private int size;
	
	public GroceryCart1(int length)
	{
		cart = new GroceryItem[length];
		size = 0;
	}
	
	public void insert(GroceryItem item)
	{
		if(cart.length > size)
		{
			cart[size] = item;
			size++;
		}
		else
		{
			System.out.println("Cart is full");
		}
	}
	public void printRecipt()
	{
		double cost = 0.0;
		for(int i = 0; i < size; i++)
		{
			System.out.println(cart[i]);
			cost += cart[i].getPrice();
		}
		System.out.printf("Total cost: $%.2f\n", cost);
	}
	public GroceryItem[] listAbovePrice(double price)
	{
		GroceryItem[] newCart = new GroceryItem[size];
		int newSize = 0;
		for(int i = 0; i < size; i++)
		{
			if(cart[i].getPrice() > price)
			{
				newCart[newSize] = cart[i];
				newSize++;
			}
		}
		return newCart;
	}
}
