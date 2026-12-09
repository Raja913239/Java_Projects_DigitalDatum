package Java.OOP;

/*
why we need interface..

*/

interface Computer{
    void code();
}

class Laptop implements Computer{
    public void code(){
        System.out.println("Coding in laptop....");
    }
}
class Desktop implements Computer{
    public void code(){
        System.out.println("Coding in Desktop....");
    }
}

class Dev{
    public void devApp(Computer com)  
    {
        com.code();
    }
}



public class Interface1 {
    public static void main(String[] args) {
        Computer l1 = new Laptop(); // Interface reference
        Computer de1 = new Desktop(); // Interface reference 
        
        Dev d1 = new Dev();
        d1.devApp(de1);

    }
}
