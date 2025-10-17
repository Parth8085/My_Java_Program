package com.JAVA_Assignments2;

public class ArrFact {
	public static void factorial(int arr[])
	{
		
		for(int i=0;i<arr.length;i++)
		{
			int fact=1;
			for(int j=arr[i];j>0;j--)
			{
				fact=fact*j;
			}
			System.out.println(fact);
		}
	
		
		
	}

	public static void main(String[] args) {
		int arr[]= {5,6};
		factorial(arr);
		

	}

}
