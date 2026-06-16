package ComD;
class D{
	public int a=10;
	//public can every where 
	private int b=20;
	//private can access with in the class only
	protected int c=30;
	//protected can access within the class +different package + is a realtonship(childclass)
	int d=40;
	//default can access same package  only
	void disply() {
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		
	}
}
	class B extends D{ //IS A REALTION
		void disply() {
			System.out.println(a);
			//System.out.println(b); IS PRIVATE WE CAN'T ACCESS
			System.out.println(c);
			System.out.println(d);
			
		}
	}
class C {
	void disply() { // HAS A REALTION
		D M=new D();
		System.out.println(M.a);
		//System.out.println(b); IS PRIVATE WE CAN'T ACCESS
		System.out.println(M.c);
		System.out.println(M.d);
		
	}
}
public class Acess_modif {
public static void main(String[] args) {

D d = new D();
        B b = new B();
        C c = new C();

        d.disply();  // Parent class access
        b.disply();  // IS‑A access
        c.disply(); 

	}

}
