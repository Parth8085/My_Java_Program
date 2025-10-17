package com.demo.dao;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Scanner;
import com.demo.beans.Customer;
import com.demo.beans.Items;

public class OrderDaoImpl implements OrderDao{
	static Map<Customer, List<Items>> hm;
	static {
		hm = new HashMap<>();
		Customer c1 = new Customer(101, "Vighnesh", "8975490653");
		List<Items> lst = new ArrayList<>();
		lst.add(new Items(1001, "Chair", 34, 5678));
		lst.add(new Items(1002, "Table", 30, 7678));
		hm.put(c1, lst);

		Customer c2 = new Customer(102, "Mitesh", "8534984375");
		List<Items> lst1 = new ArrayList<>();
		lst1.add(new Items(1001, "Shelf", 40, 2678));
		lst1.add(new Items(1002, "drawer", 20, 5678));
		hm.put(c2, lst1);
		
		
	}
	@Override
	public boolean addnew() {
		Scanner sc = new Scanner(System.in);
		//accept customer details
		System.out.println("Enter Customer's id: ");
		int cid = sc.nextInt();
		System.out.println("Enter Customer's Name: ");
		String cname = sc.next();
		System.out.println("Enter Customer's Moile no: ");
		String mob = sc.next();
		
		System.out.println("Enter item id:");
		int iid= sc.nextInt();
		System.out.println("Enter item name:");
		String iname = sc.next();
		System.out.println("Enter item Quantity: ");
		int qty = sc.nextInt();
		System.out.println("Enter item price: ");
		double price = sc.nextDouble();
		
		
		
		
		return false;
	}
}







