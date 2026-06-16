package ComD;
class A{
	A(int a){
		
			System.out.println(a);
			
		}
		A(int a , int b){
			System.out.println(a+b);
		}
		//same constructor name +different parameter list +in same class
		void dis(int a ,int b) {
			System.out.println("Rectanagle :"+ a*b);
		}
		void dis(int r) {
			System.out.println("Circle :"+2*3.14*r*r);
		}
	}
public class Methodoverl {
	public static void main(String[] args) {
		A a=new A(10);
		A b=new A(10,20);
		a.dis(10,20);
		a.dis(10);

	}

}
