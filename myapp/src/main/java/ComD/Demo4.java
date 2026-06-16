package ComD;
import java.util.*;

public class Demo4 {
    public static void main(String[] args) {

        // HashMap<Integer,String> map = new HashMap<>();        // no dup + no order
        // LinkedHashMap<Integer,String> map = new LinkedHashMap<>(); // insertion order
        TreeMap<Integer, String> map = new TreeMap<>();          // sorted order

        map.put(222, "Ganesh");
        map.put(555, "Suresh");
        map.put(333, "Manish");
        map.put(333, "Abhishek"); // duplicate key → value replaced
        map.put(888, "Siddu");
        map.put(777, "Prakash");

        Set<Map.Entry<Integer, String>> s = map.entrySet();
        Iterator<Map.Entry<Integer, String>> i = s.iterator();

        while (i.hasNext()) {
            System.out.println(i.next());
        }
    }
}