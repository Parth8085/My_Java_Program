package com.JAVA.Oop;
import java.util.Scanner;

public class TestStudentArrray {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		int choice = 0;
		
		do {
			System.out.println("1.Add new Student \n2.Display all Students \n3. Search by Id "
					+ "\n4. Search by Name \n5. Update marks \n 6. Exit ");
			
			System.out.println("Ennter your choice:");
			choice = sc.nextInt();
			switch(choice) {
				//Add new Student
				case 1:
					
					break;
					
				//Display all Students
				case 2:
					break;
					
				// Search by Id 
				case 3:
					break;
					
				//Search by Name
				case 4:
					break;
					
				//Update marks
				case 5:
					break;
					
				//Exit
				case 6:
					break;
					
				default:
					break;
				
			}
			
		}while(choice!=6);
	}

}
