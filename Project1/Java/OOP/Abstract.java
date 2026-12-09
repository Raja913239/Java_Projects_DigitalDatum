package Java.OOP;


//Abstract keyword..
/*
    we can create Abstract Class and methods..
    if we want to declare a method not defining it..
    Abstract class will have abstract methods and normal methods..

    with Abstract class we cant create a object. 
    if we want to create a object we need use concrete class which define all abstract methods 
    from abstract class.  

*/
abstract class Car{ // Abstract Class

    public abstract void drive(); // Abstract Method.. 

    public void playMusic(){
        System.out.println("Music..");
    }
}

class BMW extends Car{ // Concrete class
// if we are inheriting Abstract class we need to define all Abstract methods it is needed..
    public void drive(){
        System.out.println("Drive..");
    }
}


public class Abstract { 
    public static void main(String a[]){

        //Car c = new Car(); // we cant create object of abstract class.. here Car is Abstract Class..

        //c.playMusic(); wont work..

        BMW b = new BMW(); // Inherited class can create a Obj and also call super class methods also..

        b.drive();
        b.playMusic();

    }
}
