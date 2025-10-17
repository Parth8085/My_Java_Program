package com.demo.service;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


import com.demo.beans.Employee;
import com.demo.dao.EmployeeDaoImpl;
import com.demo.dao.EmplyeeDao;

public class EmplyeeServiceImpl implements EmplyeeService {

	 private EmplyeeDao edao;
	    
	    
		public void EmployeeServiceImpl() {
			edao=new EmployeeDaoImpl();
		}


		@Override
		public boolean addNewEmployee() {
			Scanner sc=new Scanner(System.in);
			System.out.println("enter id");
			int empid=sc.nextInt();
			System.out.println("Enter name");
			String nm=sc.next();
			System.out.println("enetr salary");
			double sal=sc.nextDouble();
			System.out.println("entr joining date (dd/mm/yyyy)");
			String dt=sc.next();
			LocalDate ldt=LocalDate.parse(dt,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			Employee e=new Employee(empid,nm,sal,ldt);
			return edao.save(e);
		}


		@Override
		public List<Employee> displayAll() {
			return edao.findAll();
		}


		@Override
		public Employee searchById(int eid) {
			return edao.findById(eid);
		}


		@Override
		public boolean deleteById(int eid) {
			return edao.removeById(eid);
		}


		@Override
		public List<Employee> findByName(String nm) {
			return edao.findByName(nm);
		}
}
