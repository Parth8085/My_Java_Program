package com.Java.Exec;

public class Nested_Practice {

	public static void main(String[] args) {
		try
		{
			int arr[]=new int[4];
			try
			{
				int b=0;
				int c=1/b;
				
			}catch(Exception e)
			{
				System.out.println("Exception thrown" +e);
			}
			System.out.println("Accesing the array element" +arr[6]);
		}catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("EXCEPTION THROWN" +e);
		}
		
		}

}
