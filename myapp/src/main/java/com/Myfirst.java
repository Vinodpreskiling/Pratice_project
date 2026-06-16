package com;
class Parent{
	public int site =2;
	public int cost=50000;
	public String name="BMW";
	void display() {
		System.out.println("SITE IS :"+site);
		System.out.println("Cost is :"+cost);
		System.out.println("NAME IS :"+name);
	}
}
class Child extends Parent{
	void use() {
		System.out.println("SITE IS :"+site);
		System.out.println("Cost is :"+cost);
		System.out.println("NAME IS :"+name);
	}
}

public class Myfirst {
	public  static void main(String[] args) {
		Parent p=new Parent();
		p.display();
		System.out.println("______________________");
		Child c=new Child();
		c.display();
	}

}
