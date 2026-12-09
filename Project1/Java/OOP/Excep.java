package Java.OOP;

/* Exception Handling in Java 

try{
}

catch(Exception e){

}

finally{
    // this block will always execute whether exception occurs or not..
}

throw keyword is used to throw an exception explicitly from a method or any block of code. It is followed by an instance of the Exception class or its subclass.

throws keyword is used to declare the exceptions that a method can throw. It is used in the method signature and followed by a comma-separated list of exception classes.

checked exceptions are exceptions that are checked at compile-time. These exceptions must be either caught or declared in the method signature using the throws keyword. Examples of checked exceptions include IOException, SQLException, and ClassNotFoundException.

unchecked exceptions are exceptions that are not checked at compile-time. These exceptions are usually caused by programming errors, such as null pointer dereferences or array index out-of-bounds errors. Examples of unchecked exceptions include NullPointerException, ArrayIndexOutOfBoundsException, and ArithmeticException.

custom exceptions are user-defined exceptions that can be created by extending the Exception class or its subclasses. Custom exceptions can be used to represent specific error conditions in an application and provide more meaningful error messages to the user.

*/

// class RajException extends Exception{
//     RajException(String s){
//         super(s);
//     }
// }


class A{
    public void show() throws ClassNotFoundException{

        Class.forName("OOP.Excep"); // if ur in package we need to mention like this  or else direct class name works..
    }
}
public class Excep {
    
    public static void main(String[] args) {
        // int a = 20;
        // int b = 0;

        // try{
        //     b = 10/a;
        // }
        // catch(Exception e){
        //     System.out.println("Something went wrong.. " + e); // it will excutes if any exception occurs in try block..
        // }
        // System.out.println(b);
        // System.out.println("Bye");


        // try{
        //     b = 10/a;
        //     if (b==0){
        //         throw new ArithmeticException("i dont want to print zero");
        //     }
        // }
        // catch(ArithmeticException e){
        //     b = 10/1;
        //     System.out.println("default value" + e);
        // }
        // catch(Exception e){ // Exception is a parent class it should be at the end of all catch blocks..
        //     System.out.println("Something went wrong...");
        // }

        // System.out.println(b);
        // System.out.println("Bye");

        // try{
        //     b = 10/a;
        //     if (b==0){
        //         throw new RajException("i dont want to print zero");
        //     }
        // }
        // catch(RajException e){
        //     b = 10/1;
        //     System.out.println("default value" + e);
        // }
        // catch(Exception e){ // Exception is a parent class it should be at the end of all catch blocks..
        //     System.out.println("Something went wrong...");
        // }

        // System.out.println(b);
        // System.out.println("Bye");
        
        // throws

        A obj = new A();

        try{
            obj.show();
            System.out.println("Class was found");

        }
        catch(ClassNotFoundException e){
            System.out.println("Class was not found..");
        }


    }
}
