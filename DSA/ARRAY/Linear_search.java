package ARRAY;

import java.util.*;

public class Linear_search
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		int arr[] = {1,2,3,4,5,6,7,8,9,10};
		int key;
		System.out.println("Enter the key element");
		key = sc.nextInt();
		for(int i = 0 ; i < arr.length ; i++)
		{
			if (key == arr[i])
			{
				System.out.println("Element found in index:"+i);
			
				return;
			}	 
		}
		System.out.println("Element not found");
	}
}
