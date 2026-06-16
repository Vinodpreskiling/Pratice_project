package src.collections;

import java.util.*;

public class Demo3 {
    public static void main(String[] args) {

        // LIST : allows duplicates
        // ArrayList al = new ArrayList();   // best for search, worst for add/delete
        // LinkedList al = new LinkedList(); // best for add/delete, worst for search
        // Vector al = new Vector();         // legacy class
        // Stack al = new Stack();           // legacy class

        // SET : no duplicates
        // HashSet al = new HashSet();        // no order
        // LinkedHashSet al = new LinkedHashSet(); // insertion order
        TreeSet<Integer> al = new TreeSet<>();    // no duplicate + sorted order

        al.add(400);
        al.add(500);
        al.add(400);
        al.add(500);
        al.add(124);
        al.add(111);
        al.add(999);

        Iterator<Integer> i = al.iterator();
        while (i.hasNext()) {
            System.out.println(i.next());
        }
    }
}