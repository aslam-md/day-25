package com.codegnan.Inheritance;

public class Manager extends Employee {

	String department;
	public Manager(String name,double salary,String department) {
		this.name=name;
		this.salary=salary;
		this.department=department;
		
	}
	//overriding
	public void displaymanagerInfo() {
		System.out.println("Manager details are : ");
		System.out.println("-------------------------");
		System.out.println("managers name is :"+name);
		System.out.println("managers salary is :"+salary);
		System.out.println("managers dept is : "+department);
	}
}
