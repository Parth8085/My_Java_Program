package com.Java.Has_a;

public class Page {
	int pageNumber;
	String content;
	
	public Page(int pageNumber,String content)
	{
		this.pageNumber=pageNumber;
		this.content=content;
	}
	public void displayPage()
	{
		System.out.println("Page" +pageNumber+ "-----------");
		System.out.println(content);
		System.out.println("-----------");
	}

}
