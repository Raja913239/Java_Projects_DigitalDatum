package Java.Sample1;
/*
    Wrapper classes are like Object 
*/


public class Wrappers {
    public static void main(String [] args){

        // int a = new Int(); here we can't create a Int class we dont have for primitive data types...
        // a = 10;
        // System.out.println(a);  

        int n1 = 10;
        Integer n2 = n1;  // this is Auto-Boxing 
        //Integer n2 = Integer.valueOf(n1); // this is normal or manual boxing

        int n3 = n2; // Auto - unboxing..
        //int n3 = n2.intValue(); manual unboxing... 

        /*
        System.out.println(n1+" "+n2+" "+n3);

        Double d = 2.0;
        Float f = 2.3f;
        Boolean b = true;
        Character ch = 'A';
        
        */
    

        // String to Int

        String str = "12";
        int n4 = Integer.parseInt(str);
        System.out.println(n4*2);

    }
}
