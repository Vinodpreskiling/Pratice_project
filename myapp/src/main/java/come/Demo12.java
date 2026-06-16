package come;
interface bank{
	void roi();
	default void strid() {
		System.out.println("default method :");
	}
	//if add abstract method it all distribute to child class
	static void acc_no() {
		System.out.println("static method:");
	}
}
class sbi implements bank{
	public void roi() {
		
	}
}
class Axis implements bank{
	public void roi() {
		
	}
}
public class Demo12 {

	public static void main(String[] args) {
		bank.acc_no();
		sbi s=new sbi();
		s.strid();
		
		

	}

}
