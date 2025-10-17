package com.Java.HasA;

public class Player {
	private int pid;
	private String pname;
	private String speciality;
	
	
	public Player() {
		super();
		
	}
	
	public Player(int pid, String pname, String speciality) {
		this.pid=pid;
		this.pname=pname;
		this.speciality=speciality;
	}
	
	public void pid(int pid) {
		this.pid=pid;
	}
	
	public int getPid() {
		return pid;
	}
	
	public void setPname(String pname) {
		this.pname=pname;
	}
	
	public String getPname() {
		return pname;
	}
	
	public void setSpeciality(String speciality) {
		this.speciality= speciality;
	}
	
	public String getSpeciality() {
		return speciality;
	}	
	

}
