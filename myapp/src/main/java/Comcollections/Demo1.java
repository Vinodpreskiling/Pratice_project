package Comcollections;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;

	 class Developer {
	    int id;
	    String name;
	    int age;
	    double salary;
	    String desig;
	}
	 
	public class Demo1 {
	    public static void main(String[] args) {
	 
	        ArrayList al = new ArrayList(3);
	 
	        al.add(100);
	        al.add(200);
	        al.add(300);
	        al.add(666);
	        al.add(999);
	        al.add(456);
	        al.add(14.6);
	        al.add("Thanesh");
	        al.add('A');
	        al.add(true);
	        al.add(new Date());
	        al.add(new Developer());
	 
	        Iterator i = al.iterator();
	 
	        while (i.hasNext()) {
	            System.out.println(i.next());
	        }
	    }
	
	 	

	}


