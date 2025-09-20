package com.codegnan.Inheritance;

public class Manager2 extends Employee2 {

	double bonus;
	double allowance;
	
	public Manager2(String name, double salary) {
		super(name, salary);
		
	}
	
	
	
	public void calculatesalary(double bonus) {
		this.bonus=bonus;
		double sum1=salary+bonus;
		System.out.println("salary + bomus is :"+sum1);
	}
	public void calculatesalary(double bonus,double allowance) {
		this.bonus=bonus;
		this.allowance=allowance;
		double sum2=salary+bonus+allowance;
		
		System.out.println("bonus ,salary +allowance: "+sum2);
	}
}
