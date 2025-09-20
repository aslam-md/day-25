package com.codegnan.Inheritance;

public class InheritanceDemo {

	public static void main(String[] args) {
		Parent p=new Parent();
		p.MethodOne();
		
		child c=new child();
		c.methodtwo();
		c.MethodOne();
		
		Parent p1=new child();
		p1.MethodOne();
	//	p1.methodTwo();
		
	//	child c1=new Parent();

	}

}
