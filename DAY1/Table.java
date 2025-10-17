//W.A.P to accept number from cmd and pass it to the func Printable() which display the table fo the given number 

import java.util.Scanner;
class Table{
  	public static void printTable(int n)
      {
	for(int i =1;i<=10;i++)
	{
	System.out.println(n +"*" +i +"="+(n*i));
	}
     
      }
      public static void main(String args[])
	{
	if(args.length<0)
	{
	System.out.println("Error Please pass atleast one param");
	}
 	else{
	Table.printTable(Integer.parseInt(args[0]));
	}
	
	

	}
}