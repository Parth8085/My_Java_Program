import java.util.Scanner;
class MaxNumber{
	public static void main(String[]args){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the numbers");
	int a=sc.nextInt();
	int b=sc.nextInt();
	int c=sc.nextInt();
	if(a>b&&a>c){
	System.out.println("A number will be greater");
	}
	else if(b>c&&b>a){
	System.out.println("B number will be greater");	
	}
	else{
	System.out.println("C number will be greater");
	}
	sc.close();
	}
  }