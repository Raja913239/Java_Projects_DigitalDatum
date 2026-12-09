package Java.Streams;

import java.util.*;


class Student{
    private String name;
    private int age;

    public Student() {
    }

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student [name=" + name + ", age=" + age + "]";
    }

    
}

public class Stream1 {
    public static void main(String[] args) {
    
        //List<Integer> l1 = Arrays.asList(4,5,2,9,3,8); // asList methods to get list of Integers..

        // Stream<Integer> s1 = l1.stream();
        // Stream<Integer> s2 = s1.filter(n -> n%2==0);
        // Stream<Integer> s3 = s2.map(n -> n*2);
        // int res = s3.reduce(0, (c,e) -> c+e);

        // int res = l1.stream()
        //             .filter(n -> n%2==0)
        //             .map(n -> n*2)
        //             .reduce(0,(c,e) -> c+e);
                    
        //System.out.println(res);
    
       // l1.forEach(n -> System.out.println(n)); // for each methods in List..

       //Parallel Streams
        /*int size = 10000;
        List<Integer> l2 = new ArrayList(size);

        Random rd = new Random();

        for(int i=1;i<=size;i++){
            l2.add(rd.nextInt(100));
        }

        long seq1 = System.currentTimeMillis();
        
        int sum1 = l2.stream()
                    .map(i -> i*2)
                    .mapToInt(i -> i)
                    .sum();
        long eseq1 = System.currentTimeMillis();


        long seq2 = System.currentTimeMillis();
        int sum2 = l2.parallelStream()
                    .map(i -> i*2)
                    .mapToInt(i -> i)
                    .sum();
        
        long eseq2 = System.currentTimeMillis();

        System.out.println(sum1+" "+sum2);
        System.out.println("seq " + (eseq1-seq1));
        System.out.println("para "+ (eseq2-seq2));

        

        //Optional from 1.8 version
        // is used in place of null values or null pointer exception..

        List<String> name = Arrays.asList("Raj","Rav","Mam","Min");

        Optional<String> xname = name.stream()
                            .filter(n -> n.contains("x"))
                            .findFirst(); // findfirst may or may not get values so we used optional..
        

        //System.out.println(xname);
        //System.out.println(xname.orElse("Not Found"));
        // if we dont want to use optional we can use like this also if we are getting Null pointer exception..

        String xname1 = name.stream()
                            .filter(n -> n.contains("x"))
                            .findFirst()
                            .orElse("Not Found"); 

        // we can replace with orElse so if it not returns any values it will shows this value..
        System.out.println(xname1);

        

        //Method References..

        List<String> name = Arrays.asList("Raj","Rav","Mam","Min");
        // we want to convert all names into upper case in list

        // Normal way with streams..
        List<String> uname = name.stream()
                                .map(n -> n.toUpperCase())
                                .toList(); // it will return List values..
        
        System.out.println(uname);

        // with method reference..

        List<String> uName = name.stream()
                                .map(String::toUpperCase)
                                .toList();
        
        uName.forEach(System.out::println);,

        */

        //Constructor Reference..


        List<String> name = Arrays.asList("Maxxx","Ravi","Raju","Raja");
        
        List<Student> stud = new ArrayList<>();

        // with for loop adding into student list..
        // for(String n: name){
        //     stud.add(new Student(n));
        // }

        // with stream api

        // stud = name.stream()
        //             .map(n -> new Student(n))
        //             .toList();
        
        //Constructor reference..
        stud = name.stream()
                    .map(String::toUpperCase) // Method reference..
                    .map(Student::new) // Constructot reference..
                    .toList();

        System.out.println(stud);

        
                        


    }

}
