package com.demo.test;

import java.util.Scanner;

import com.demo.service.OrderService;
import com.demo.service.OrderServiceImpl;

public class TestOrderManagement {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		OrderService oservice = new OrderServiceImpl();
		int choice = 0;
		do {
			System.out.println("1. add new customer\n2. display all\n3. display by customer");
			System.out.println("4. delete customer\n5. add a new item in existing order");
			System.out.println("6. delete item from existing order\n7.exit\n ");
			System.out.println("Please enter your choice: ");
			choice = sc.nextInt();

			switch (choice) {
			// add new customer
			case 1 -> {
				boolean status = oservice.addNewcustomer();
				if(status) {
					System.out.println("Customer is added Sucessfully.");
				}
				else {
					System.out.println("Not Added.");
				}
			}
			// display all
			case 2 -> {
			}
			// display by customer
			case 3 -> {
			}
			// delete customer
			case 4 -> {
			}
			// add a new item in existing order
			case 5 -> {
			}
			// delete item from existing order
			case 6 -> {
			}
			// exit
			case 7 -> {
				sc.close();
				System.out.println("Thank you for visiting...");
			}

			default -> {
				System.out.println("You have entered a wrong choice!");
			}
			}

		} while (choice != 7);

	}
}
