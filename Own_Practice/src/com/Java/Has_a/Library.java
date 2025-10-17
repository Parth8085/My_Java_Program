package com.Java.Has_a;

public class Library {

	public static void main(String[] args) {
		Book novel=new Book(4,"Java Book-Written By Parth");
		novel.addPages(0, "Why not to read this");
		novel.addPages(1, "No need of reading this");
		novel.addPages(2, "Pure time waste");
		novel.addPages(3, "Ab tk ruke ho to padh hi lo");
		
		novel.readBook();
		

	}

}
