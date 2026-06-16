package Comf;

public class Demo3 {

	public static void main(String[] args) {
  int a[]= {0,10,20,30,40,50};
  System.out.println(a[6]);
  //Array size -6 -valid index 0-5--array outof bound exception
	
	String num="100";
	//String num1="100A";
	//Number formation Exception
	//"100A" is not valid integer
	int n=Integer.parseInt(num);
	System.out.println(n);
	String s="vinod";
	System.out.println(s.length());
	s=null;
	System.out.println(s.length());
	String s1="java";
	System.out.println(s1.charAt(10));
	//StringIndexoutofBoundEXception
	int ar[] =new int[-5];
	//negtiveArraysize Exception
//Integer i=(integer).obj//class exception	
	}

}
