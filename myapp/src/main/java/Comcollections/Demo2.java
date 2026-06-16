package Comcollections;
 
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
 
public class Demo2 {
    public static void main(String[] args) {
 
        LinkedList al = new LinkedList();
 
        al.add(400);
        al.add(500);
        al.add(124);
        al.add(111);
        al.add(999);
        al.add(567);
        al.add(4, 444);   // insert at index 4
 
        // Iterator
        Iterator i = al.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }
 
        // Methods
        System.out.println(al.contains(400));
        System.out.println(al.isEmpty());
        System.out.println(al.size());
        System.out.println(al);
 
        al.remove(0);
        System.out.println(al);
 
        // al.clear();
        // System.out.println(al);
 
        Collections.sort(al);
        System.out.println(al);
 
        Collections.reverse(al);
        System.out.println(al);
 
        System.out.println(al.getFirst());
        System.out.println(al.getLast());
        System.out.println(al.get(3));
 
        System.out.println(al.removeFirst());
        System.out.println(al);
 
        al.removeLast();
        System.out.println(al);
    }
}