package com.Java.Exec;

public class ExcepTest2 {

	public static void main(String[] args) {
		try {
			int arr[]=new int[3];
			int b=0;
			int c=1/b;
			System.out.println("Here i want to access the 5th element of the array" +arr[3]);
			
		}catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Exception will be thrown" +e);
		}
		catch(Exception e)
		{
			System.out.println("Another exception thrown" +e);
		}
		System.out.println("Out of the scope");
		
		

	}

}
