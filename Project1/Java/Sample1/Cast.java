package Java.Sample1;
/*
type casting

to convert from one type to other type...

Upcasting and Downcasting
*/


class A{

    public void show1(){
        System.out.println("A show");
    }
}

class B extends A{
    public void show2(){
        System.out.println("B show");
    }
}


public class Cast {
    public static void main(String [] args){
        A obj = (A) new B(); // this UP casting...
        obj.show1();
        //obj.show2(); we cant use B methods.. we can use only reference type methods only..


        B obj1 = (B) obj; // Down Casting..
        obj1.show2();
        obj1.show1();

    }
}
