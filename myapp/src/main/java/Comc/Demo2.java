package Comc;
class C{
	int x=100;
	static int y=10;
	static int m=1000;
	static void disp() {
		System.out.println("hellow display:");
		
	}
}
public class Demo2 {

	public static void main(String[] args) {
		
     // C c=new C();
     // System.out.println(c.x);
      System.out.println(C.y);
     C.disp();
	}

}
