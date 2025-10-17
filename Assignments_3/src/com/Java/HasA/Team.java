package com.Java.HasA;

public class Team {
	private int tid ;
	private String tname;
	private Player cap;
	private Player plist[];
	private int size;
	
	public Team() {
		super();
		
	}
	
	public Team(int tid, String tname, Player cap,Player[] plist, int size ) {
		this.tid=tid;
		this.tname=tname;
		this.cap=cap;
		this.plist=plist;
		this.size=size;
		
	}
	
	
	public void setTid(int tid) {
		this.tid=tid;
	}
	
	public int getTid() {
		return tid;
	}
	
	
	public void setTname(String tname) {
		this.tname=tname;
	}
	
	public String getTname() {
		return tname;
	}

	public Player getCap() {
		return cap;
	}

	public void setCap(Player cap) {
		this.cap = cap;
	}

	public Player[] getPlist() {
		return plist;
	}

	public void setPlist(Player[] plist) {
		this.plist = plist;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}
	
	
	
	

}
