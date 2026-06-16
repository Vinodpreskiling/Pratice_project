package ComD;
//final class car  we cant in herit the property
class car{
	final int spped=250;
	final void gare() {
		System.out.println("5 gare car ");
	}
}
class Bmw extends car{
	//@override
	/*void gare() {
		we can't override final method
	}*/
}
public class Final {

	public static void main(String[] args) {
		Bmw b=new Bmw();
		System.out.println(b.spped);
		//b.speed =2500 // we can't change or re-assign
		System.out.println(b.spped);
		b.gare();
		//final in terms of class - we ca't in herit 
		//final in terms of method - we can't override
		//final in terms of object - we can't re-assign or change 

	}

}
