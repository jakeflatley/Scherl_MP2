package edu.monmouth.cs176.s1390803.mp2;
import java.util.ArrayList;

public class Tester 
{
	public static void printOutList(GroceryItem[] list)
	{
		for(int i = 0; i < list.length; i++)
		{
			if(list[i] != null)
			{
				System.out.println(list[i]);
			}
		}
	}
	public static void printOutList(ArrayList<GroceryItem> list)
	{
		for(int i = 0; i < list.size(); i++)
		{
			System.out.println(list.get(i));
		}
	}
	public static void main(String[] args)
	{
		GroceryCart1 cart1 = new GroceryCart1(100);
		GroceryCart2 cart2 = new GroceryCart2();
		
		cart1.insert(new GroceryItem("Eggs", 12.50));
		cart1.insert(new GroceryItem("Milk", 2.50));
		cart1.insert(new GroceryItem("Cheese", 5.00));
		cart1.insert(new GroceryItem("Bread", 9.99));
		cart1.insert(new GroceryItem("Apple", 1.95));
		cart1.printRecipt();
		System.out.println();
		printOutList(cart1.listAbovePrice(7));
		
		System.out.println();
		
		cart2.insert(new GroceryItem("Eggs", 12.50));
		cart2.insert(new GroceryItem("Milk", 2.50));
		cart2.insert(new GroceryItem("Cheese", 5.00));
		cart2.insert(new GroceryItem("Bread", 9.99));
		cart2.insert(new GroceryItem("Apple", 1.95));
		cart2.printRecipt();
		System.out.println();
		printOutList(cart2.listAbovePrice(7));
		
	}
}
