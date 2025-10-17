package com.demo.beans;

import java.util.Objects;

public class Customer {

	private int cid;
	private String Cname;
	private String mob;
	
	public Customer() {
		super();
	}

	public Customer(int cid, String cname, String mob) {
		super();
		this.cid = cid;
		Cname = cname;
		this.mob = mob;
	}

	@Override
	public int hashCode() {
		System.out.println("in hashcode "+cid);
		return cid; ///+cname.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		System.out.println("in equals method "+this.cid+"-----"+((Customer)obj).cid);
		return this.cid==((Customer)obj).cid;
	}

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public String getCname() {
		return Cname;
	}

	public void setCname(String cname) {
		Cname = cname;
	}

	public String getMob() {
		return mob;
	}

	public void setMob(String mob) {
		this.mob = mob;
	}
	

	@Override
	public String toString() {
		return "Customer [Cid:" + cid + ", Cname:" + Cname + ", Mob:" + mob + "]";
	}

	
}
