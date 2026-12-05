package Collections;

import java.util.*;


class Student implements Comparable{

    

}

public class Collect2 {
    public static void main(String [] args){

        Comparator<Integer> com = new Comparator<Integer>()
        {

            public int compare(Integer i, Integer j){
                if(i%10 > j%10)
                    return 1; // used for sort
                else
                    return -1; // no change..
            }
        };

        List<Integer> l1 = new ArrayList<>();

        l1.add(99);
        l1.add(32);
        l1.add(41);
        l1.add(56);

        //Collections.sort(l1); one type of sorting..

        // second digit sorting.. 
        Collections.sort(l1, com);

        System.out.println(l1);





    }
}
