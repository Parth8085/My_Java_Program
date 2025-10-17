package com.JAVA_Assignments2;

public class StuBasic {
	public int roll_no;
	public String name;   //they are public so we do not need to make getter setter for this
	StuBasic(int roll_no,String name)
	{
		this.roll_no=roll_no;
		this.name=name;
	}
	

	public static void main(String[] args) {
		StuBasic arr[];
		arr=new StuBasic[6];
		arr[0]=new StuBasic(1,"Parth");
		arr[1]=new StuBasic(2,"Ram");
		arr[2]=new StuBasic(3,"Atul");
		arr[3]=new StuBasic(4,"Anmol");
		arr[4]=new StuBasic(5,"Krish");
		arr[5]=new StuBasic(6,"Arshpret"); 
		//for element if not present in the array IndexOutofBoundException will be there
		
		
		System.out.println("The data of the students will be this:");
		for(int i=0;i<arr.length;i++)
		{
			System.out.println("Element at "  +i+ " { " +arr[i].roll_no+ " " +arr[i].name+" } ");
		}
		

	}

}










