package com.demo.beans;

import java.util.Objects;

public class Items {
	private int iid;
	private String iname;
	private int qty;
	private double price;
	
	public Items() {
		super();
	}

	public Items(int iid, String iname, int qty, double price) {
		super();
		this.iid = iid;
		this.iname = iname;
		this.qty = qty;
		this.price = price;
	}

	@Override
	public int hashCode() {
		return Objects.hash(iid, iname, price, qty);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Items other = (Items) obj;
		return iid == other.iid && Objects.equals(iname, other.iname)
				&& Double.doubleToLongBits(price) == Double.doubleToLongBits(other.price) && qty == other.qty;
	}

	public int getIid() {
		return iid;
	}

	public void setIid(int iid) {
		this.iid = iid;
	}

	public String getIname() {
		return iname;
	}

	public void setIname(String iname) {
		this.iname = iname;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	
	@Override
	public String toString() {
		return "Items [iid=" + iid + ", iname=" + iname + ", qty=" + qty + ", price=" + price + "]";
	}
	
	

}
