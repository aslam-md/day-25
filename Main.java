package com.codegnan.Inheritance;

public class Main {

	public static void main(String[] args) {
		
		Employee e1=new Manager("alice",90000,"hr");
		e1.displayInfo();
		
		Employee e2=new Developer("malli",50000,"java");
		e2.displayInfo();
		
		Employee e3=new Employee();
		e3.displayInfo();
		
		
	}

}
