//Taking number from the command

import java.util.Scanner;
class TestCommand{
	public static void main(String[]args){
	System.out.println("Number of args" +args.length);
	if(args.length<=0){
	System.out.println("Atleast one value is mandatory to give");
	}
	else{
	for(int i=0;i<args.length;i++)
	{
	 System.out.println("Hello these are the arguments that i have written in the command line: " +args[i]);
	}
	}
      }
  }
