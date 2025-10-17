package com.JAVA_Assignments2;

public class Employee {
	private int Salary;
	private String Name;
	Employee()
	{
		Name=null;
		Salary=0;
	}
	Employee(int Salary,String Name)
	{
		this.Name=Name;
		this.Salary=Salary;
	}
	
	public void setName(String Name)
	{
		this.Name=Name;
	}
	public void setSalary(int Salary)
	{
		this.Salary=Salary;
	}
	public String getName()
	{
		return Name;
	}
	public int getSalary()
	{
		return Salary;
	}
	public void displayAll()
	{
		System.out.println("The Name of the Employee will be " +Name);
		System.out.println("The Salary of the Employee will be " +Salary);
	}

	public static void main(String[] args) {
		Employee emp=new Employee(2000000000,"Parth");
		emp.displayAll();
		
	

	}

}
