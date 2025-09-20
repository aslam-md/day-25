package com.codegnan.Inheritance;

public class Main_02 {

	public static void main(String[] args) {
		Employee2 e1=new Employee2("nagu",450000.0);
		e1.calculatesalary();

		Manager2 m1=new Manager2("nagu",65000.0);
		m1.calculatesalary();
		
		
		m1.calculatesalary(45000);
		
		m1.calculatesalary(45000,25000);
		
		
	}

}
