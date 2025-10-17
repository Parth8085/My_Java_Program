//Adding the number till range

import java.util.Scanner;
class AddNumber{
	public static void main(String[]args){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the numbers");
	int n=sc.nextInt();
	int sum=0;
	for(int i=0;i<n;i++)
	{ 
	 sum=sum+i;
	}
	System.out.println("Sum: "+sum);
	sc.close();
	}
  }
