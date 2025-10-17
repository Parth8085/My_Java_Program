package com.JAVA_Assignments2;

public class ArrSum {
	
	public static void addition(int []arr)
	{
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			sum+=arr[i];
		}
		System.out.println("Sum of the array will be: " +sum);
		
	}
	

	public static void main(String[] args) {
		int arr[]= {4,5,8,9,10};
				addition(arr);
		

	}


}
