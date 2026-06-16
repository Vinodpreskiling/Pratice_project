package ComB;
class A{
	A(){
		System.out.println("A is the constractor....");
	}
	A(int a){
		System.out.println("A is the constractor...." +a);
	}
}
class B extends A{
	B(){
		System.out.println("B is the constractor....");
	}
	B(int B){
		System.out.println("B is the constractor...." +B);
	}
}
public class Cons {


	public static void main(String[] args) {
		A a=new A();
	//as soon as we call the child class , it's automatically create object for
		//for parent class default constrautor 
		B b=new B(10);

	}

}
