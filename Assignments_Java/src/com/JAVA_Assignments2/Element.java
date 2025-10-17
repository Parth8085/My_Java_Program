package com.JAVA_Assignments2;

import java.util.Scanner;
public class  Element
{
    public static void acceptData(int arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the array elements");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
        
    }
       public static void displayData(int arr[])
    {
        for(int i=0;i<arr.length;i++)
        {
             System.out.println(arr[i]);
        }
        
    }
  
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of an array");
        int size=sc.nextInt();
        int arr[] =new int[size];
        acceptData(arr);
        displayData(arr);
        
        
    }
}