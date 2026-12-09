package Java.OOP1;

import java.io.IOException;

public class Input {

    public static void main(String[] args) throws IOException {
     

    System.out.println("Enter number: ");

    // InputStreamReader isr = new InputStreamReader(System.in); 
    // BufferedReader br = new BufferedReader(isr); // in older version of java we use bufferedreader for input..
        // BufferedReader is a resource..
    // int num = Integer.parseInt(br.readLine());
    // System.out.println("You entered: " + num);


        // Scanner sc = new Scanner(System.in); // Scanner is a resource..
        // int n = sc.nextInt();

        // System.out.println("number: " + n);



        // finally block to close the resource..
        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // try{
        //     int num = Integer.parseInt(br.readLine());
        //     System.out.println("You entered: " + num);
        // }
        // finally{
        //     br.close(); // closing the resource..
        //     // sc.close(); // closing the resource..

        //     // here we can any resource..
        // }


        //try with resources.. (in this we don't need to close the resource manually..)
        // try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in))){
        //     int num = Integer.parseInt(br.readLine());
        //     System.out.println("You entered: " + num);  
        // }
    }
    
}
