package Java.OOP;


// Inner Class..
/*
Class inside a Class
*/

class A{ // we can't make this outter class as Static.. 
    int a = 12;
    public void show(){
        System.out.println("Show");
    }
    class B{
        public void config(){
            System.out.println("Config");
        }
    } 
    static class C{ // we can make inner class as static..
        public void com(){
            System.out.println("Test");
        }
    }

}

abstract class D{

    public abstract void shows();
    public abstract void check();
}
public class Inner {
    public static void main(String [] args){

        A obj = new A();
        obj.show();


        // for inner non-static class we can create a object like this.
        
        A.B obj1 = obj.new B();
        obj1.config();

        // for static inner class we can create like this..
        A.C obj2 = new A.C();
        obj2.com();


        // Anonymous Inner Class

        /*
            this part is called Anonymous class because we have changed behaviour of method show();
            no name for it.
            { 
            public void show(){
                System.out.println("Show in Anonymous");
            }
        };
        */

        A objs = new A()
        { 
            public void show(){
                System.out.println("Show in Anonymous");
            }
        };
        objs.show();

        // Abstract Anonymous class
        // we all know we can't create a obj for Abstract class but here we are create object for anonymous class
        // for only one time we can use Anonymous class to change a behaviour without inheriting or overriding..
        // we can do as many abstract class in anonymous classes..
        D objd = new D() 
        {
            public void shows(){
                System.out.println("Show in Abstract Anonymous class./");
            }
            public void check(){
                System.out.println("Checked for abstract Anonymous class..");
            }
        };
        objd.shows();
        objd.check();

    }
}
