package Java.OOP;

// Interface..

/*
    why we use interfaces is if we have all methods abstract we can mention them as Interface

    we can't create a obj from interface we can use as reference only..
    when we implements interface for class we need to define all methods or else thay class may be abstract class..
    like eg: show() and config() are defined in class B.

    Y interface inheriting from X it will have access to all methods in X. so we need to implement those methods in class.

    X is not extend from A so we need to create a new object why because interfaces dont have any memory to store or change so every thing is done in class objects.
    
    class -> class we mention extends
    class -> interface we mention implements
    interface to interface we mention extends.
*/

interface A{
    // int age = 12; we can declare variable in interface but by default they are final and static. we can't change them..
    // String name = "Raj";
    void show(); // by default these methods will be public abstract.. public abstract void show();
    void config();
}

interface X{
    void drive();

}
interface Y extends X{
    void com();
}

class B implements A,Y // we can add multiple interfaces but main thing is we need to define all methods in that interfaces..
{
    public void show(){
        System.out.println("Show in class B");
    }
    public void config(){
        System.out.println("Config in class B");
    }
    public void drive(){
        System.out.println("Drive in class B from X");
    }
    public void com(){
        System.out.println("Com in class B from Y");
    }


}


public class Interface {
    public static void main(String[] args) {
        A obj = new B();
        obj.show();
        obj.config();

        // X is not extended from A so we need to create new object to access X methods..
        Y obj1 = new B();
        obj1.drive();
        obj1.com();
    }
}
