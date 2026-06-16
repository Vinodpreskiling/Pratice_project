package ComD;
class Bank{
	Bank(){
		
	}
	void roi() {
		System.out.println("Bank provide roi is 10%");
	}
}
class Axis extends Bank{
	/*Bank(){
		//constructor override not possible
	}*/
	Axis(){
		
	}
	@Override 
	void roi() {
		System.out.println("Axis Bank Proivide 12%");
	}
	
}

public class Methodoverride {

	public static void main(String[] args) {
		

	}

}
