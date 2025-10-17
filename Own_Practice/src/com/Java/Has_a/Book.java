package com.Java.Has_a;

public class Book {
	int numberOfPages;
	String title;
	Page[]pages;
	public Book(int numberOfPages,String title)
	{
		this.numberOfPages=numberOfPages;
		this.title=title;
		this.pages=new Page[numberOfPages];
	}

	public void addPages(int index,String content)
	{
		if(index>=0 && index<numberOfPages)
		{
			this.pages[index]=new Page(index+1,content);
		}
		else
		{
			System.out.println("Invalid Pages");
		}
	}
	public void readBook()
	{
		System.out.println("Here is my book" +title);
		for(Page p:pages)
		{
			if(p!=null)
			{
				p.displayPage();
			}
		}
		System.out.println("-------The file has finished reading-------");
	}
	

}
