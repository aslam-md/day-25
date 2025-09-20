package com.codegnan.Inheritance;

public class Developer extends Employee {

	String prgrmlng;
	public Developer(String name,double salary,String prgrmlng) {
		this.name=name;
		this.salary=salary;
		this.prgrmlng=prgrmlng;
		
	}
	public void displayInfo() {
		System.out.println("Developer details are : ");
		System.out.println("-------------------------");
		System.out.println("Developer name is :"+name);
		System.out.println("Developer salary is :"+salary);
		System.out.println("Developer programming language is : "+prgrmlng);
	}
}
