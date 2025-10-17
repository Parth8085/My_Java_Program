package com.JAVA.Oop;

import java.util.Date;

public class Student {
	private int id;
	private String name;
	private float m1;
    private float m2;
    private Date bdate;
    
    Student()
    {
    	id=0;
    	name= null;
    	m1=0.0f;
    	m2=0.0f;
    	bdate=null;
    }
    Student(int id,String name,float m1,float m2,Date bdate)
    {
    	this.id=id;
    	this.name=name;
    	this.m1=m1;
    	this.m2=m2;
    	this.bdate=bdate;
    	
    }
    
    
    public void setID(int id)
    {
    	this.id=id;
    }
    public void setName(String name)
    {
    	this.name=name;
    }
    public void setM1(float m1) {
    	this.m1=m1;
    }
    public void setM2(float m2) {
    	this.m2=m2;
    }
    public void setBdate(Date bdate) {
    	this.bdate=bdate;
    }
    public int getID()
    {
    	return id;
    }
    public String getName()
    {
    	return name;
    }
    public float getm1()
    {
    	return m1;
    }
    public float getm2()
    {
    	return m2;
    }
    public Date getbdate()
    {
    	return bdate;
    }
    
    public String toString()
    {
		return "Id: "+id+" Name "+name+" Marks 1: "+m1+" Marks 2: "+m2+" Date of Birth: "+new Date(2002,04,27); 
    	
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
