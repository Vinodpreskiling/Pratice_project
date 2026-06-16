package com;
class A{
	int a=10;
	int b=20;
	int c=30;
	int d=40;
	void disp() {
		System.out.println(a+b);
	}
}
class B extends A{
	void use1() {
		System.out.println(c+d);
	}
	
}
public class Demo1 {

	public static void main(String[] args) {
		A a=new A();
		a.disp();
		B b=new B();
		b.use1();

	}

}
