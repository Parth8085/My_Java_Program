package com.Java.Exec;

public class Nested_Excep {

	public static void main(String[] args) {
		try
		{
			int arr[]= new int [3];
			
			try {
				int b=0;
				int c=1/b;
				
			}catch(Exception e)
			{
				System.out.println("Exception_thrown " +e);
			}
			System.out.println("Accessing element with index 6"+arr[6]);
		}catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Exception thrown in parent try/catch block" +e);
			
		}

	}

}
