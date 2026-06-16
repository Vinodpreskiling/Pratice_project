package Comc;
class A{
	int x=1000;
}
class B extends A{
	int a=100;
	void disp(int a) {
		System.out.println("A is"+a);
		System.out.println("X is :"+super.x);
		System.out.println("A IS A:"+this.a);
	}
}
public class Super {

	public static void main(String[] args) {
		B b=new B();
		b.disp(10);

	}

}
