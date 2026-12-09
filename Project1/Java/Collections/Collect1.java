package Java.Collections;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.LinkedHashMap;

public class Collect1 {
    public static void main(String[] args) {
        
        //Collection<Integer> n = new ArrayList<Integer>(); // here we are using Collection interface to create an ArrayList object but one problem is the type. we need to mentione generic type to avoid the warning. 
        // so we can use Collection<Integer> n = new ArrayList<Integer>();

        // Collection<Integer> n = new ArrayList<Integer>(); // in <> we can use Integer, String, Double, Float, etc. but we need to use the same type in the collection.
        // n.add(3);
        // n.add(5);
        // n.add(8);
        // n.add(2);
        // n.add(9);
        // n.add("Hello"); // this will give an error because we are using generic type Integer. so we can only add Integer values to the collection.

       // List<Integer> list = new ArrayList<Integer>(); // we can convert the collection to a list using the constructor of the ArrayList class. we can also use the addAll() method to add all the elements of the collection to the list.
        //LinkedList<Integer> list2 = new LinkedList<Integer>();
    /* 
        Set<Integer> s1 = new HashSet<Integer>(); // no order but checking item is unique or not is fast. it will not allow duplicate values. if we try to add duplicate values it will not give any error but it will not add the duplicate value to the set.
        s1.add(5);
        s1.add(7);
        s1.add(2);
        s1.add(4);
       

        System.out.println("Hashset "+s1);

        Set<Integer> s2 = new LinkedHashSet<Integer>(); // it will maintain the order of insertion and it will not allow duplicate values. if we try to add duplicate values it will not give any error but it will not add the duplicate value to the set.>
        s2.add(5);
        s2.add(7);
        s2.add(2);
        s2.add(4);
        s2.add(5);

        System.out.println("LinkedHashSet "+s2);

        TreeSet<Integer> s3 = new TreeSet<Integer>(); // it will maintain the order of insertion and it will not allow duplicate values. if we try to add duplicate values it will not give any error but it will not add the duplicate value to the set.>
        s3.add(5);
        s3.add(7);
        s3.add(2);
        s3.add(4);
        s3.add(5);

        System.out.println("Tres Set "+s3);

        
        Queue<Integer> pq = new PriorityQueue<Integer>(); // Smallest items can come in first in list..
        Deque<Integer> dq = new LinkedList<Integer>(); // Linkedlist in order..
        Deque<Integer> stack = new ArrayDeque<Integer>(); // Stack acts like First in last out..
        Deque<Integer> queue = new ArrayDeque<Integer>(); // Queue acts like First in First out.
        
        //System.out.println(n);
    
        //Map Key value pair...


         Map<String, Integer> m1 = new HashMap();

        m1.put("Ap", 99);
        m1.put("Bet", 23);
        m1.put("Chi" , 76);
        m1.put("Die", 54);

        System.err.println(m1.keySet());  print keys of the map..

        System.out.println(m1.values());

        TreeMap<String, Integer> lm1 = new TreeMap<>();

        Map<String, Integer> lm1 = new LinkedHashMap<>();
        
        
        lm1.put("Chi" , 76);
        lm1.put("Ap", 99);
        lm1.put("Die", 54);
        lm1.put("Bet", 23);
        
        System.out.println(lm1.keySet());
        */



    }
}
