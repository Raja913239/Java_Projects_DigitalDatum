package Java.OOP;

/*
Funcational Interface which as only one abstract method only..
*/

@FunctionalInterface 
interface A{
    void show(); // single abstract method..
}

@FunctionalInterface 
interface B{
    void price(int i);
}

public class Interface2 {
    public static void main(String[] args) {

        // with anonymous class..
       A obj = new A(){
        public void show(){
            System.out.println("This is functional interface");
        }
       };
        obj.show();

       // with lambda expression..
       A obj1 = () -> System.out.println("Lambda Expression in funcational interface...");
       obj1.show();

       // funcational interface with parameter..

       B obj2 = new B(){
        public void price(int i){
            System.out.println("Price " + i);
        }
       };

       obj2.price(99);

         // with lambda expression..
         B obj3 = (int i) -> System.out.println("Price " + i);
         //or else..
         // B obj3 = i -> System.out.println("Price " + i);
         obj3.price(100);

    }
}
