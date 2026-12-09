package Java.Collections;

import java.util.*;


class Student implements Comparable<Student>{
    int age;
    String name;
    
    public Student(int age, String name){
        this.age = age;
        this.name = name;
    }

    public String toString() {
        return name + " " + age;
    }

    public int compareTo(Student that){
        if(this.age > that.age)
            return 1;
        else
            return -1;
    }

}

public class Collect2 {
    public static void main(String [] args){

        // Comparator<Student> com = new Comparator<Student>() // funcational Interface. 
        // {

        //     public int compare(Student i, Student j){
        //         if(i.age > j.age)
        //             return 1; // used for sort
        //         else
        //             return -1; // no change..
        //     }
        // };

        Comparator<Student> com = (i, j) -> i.age > j.age ? 1 : -1;

        // List<Integer> l1 = new ArrayList<>();

        // l1.add(99);
        // l1.add(32);
        // l1.add(41);
        // l1.add(56);

        //Collections.sort(l1); one type of sorting..

        // second digit sorting.. 
       

        // System.out.println(l1);

        // List of students..

        
        List<Student> std = new ArrayList<Student>();

        std.add(new Student(21,"Raj"));
        std.add(new Student(33,"Chey"));
        std.add(new Student(28,"Max"));
        std.add(new Student(27,"Alf"));


        Collections.sort(std, com); // here Std studnets list and Com Comparator for sorting logic as per age..

        //Collections.sort(std); we gave ability to Student class to sort my using Comparable interface. with compareTo methods..

         System.out.println(std);
        for (Student s: std){
            System.out.println(s);
        }
        


    }
}
