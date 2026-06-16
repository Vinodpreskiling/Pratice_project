package ComG;
import java.util.ArrayList;
import java.util.Iterator;
 
public class Array_list {
    public static void main(String[] args) {
 
        // we have all this things we made available
        // advantage to go for collections :
        // its a hetroginus values
        // it will allow diff Data types
        // size is Growable in Nature
        // not fixed
        // to achieve all this we have multiple classes
 
        // LIST
        // SET
        // MAP
        // QUEUE
 
        // LIST --> Interface
        // ArrayList   --> class
        // LinkedList  --> class
        // Vector      --> class
        // Stack       --> class
 
        ArrayList al = new ArrayList();
 
        al.add(100);
        al.add(200);
        al.add(300);
 
        System.out.println(al);
 
        System.out.println("==========");
 
        for (int i = 0; i < al.size(); i++) {
            System.out.println(al.get(i));
        }
 
        System.out.println("====Iterator====");
 
        Iterator i = al.iterator();
 
        while (i.hasNext()) {
            System.out.println(i.next());
        }
    }
}