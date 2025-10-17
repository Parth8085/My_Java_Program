package com.JAVA_Assignments2;

import java.util.Scanner;

public class Test2DArray {
		// to accept array elements
		public static void acceptData(int a[][]) {
			Scanner sc =new Scanner(System.in);
			System.out.println("Enter Array Elements:");
			for(int i=0; i<a.length;i++) {
				for(int j=0; j<a[i].length;j++) {
					a[i][j]=sc.nextInt();
				
				}
			}
			
		}
		//to display array elements
		public static void displayData(int a[][]) {
			//Scanner sc =new Scanner(System.in);
			System.out.println("Enter Array Elements:");
			for(int i=0; i<a.length;i++) {
				for(int j=0; j<a[i].length;j++) {
					System.out.println(a[i][j]);
				
				}
			}
			
		}
		
		//add all elements
		public static int addElements(int a[][])
		{
			int sum=0;
			for(int i=0;i<a.length;i++) {
				for(int j=0;j<a[i].length;j++) {
					sum=sum+a[i][j];
				}
			}
			return sum;
			
		}
		
		//add row wise
		public static int[] addRowwise(int a[][]) {
			int[] add = new int[a.length];
			
			for(int i=0; i<a.length; i++) {
				for(int j=0; j<a[i].length;j++) {
					add[i]=add[i]+a[i][j];
				}
			}
			
			return add;
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
}
