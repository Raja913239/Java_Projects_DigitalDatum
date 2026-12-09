package Java.OOP;

/*
Enum can have Conatant values or fields.
Constructors and Methods
we can have default constructor and paramerterized constrctor also..
*/


// enum Status{
//     Run, Fail, Success, Process; // these are constant values..
// }

// Laptop is class and Macbook so on.... are objects.. 

enum Laptop{
    Macbook(2000, "2026"), XPS(1200, "2025"), Surface, Thinkpad(999, "2023"); 

    private int price;
    private String model;
    
    // constructors are implicitly private no need to mention...
    Laptop(){ // default constructor 
        price = 999;
        model = "2024";
    }

    Laptop(int price, String model){ // parameterized constructor..
        this.price = price;
        this.model = model;
    }

    public int getPrice(){
        return price;
    }

    public void setPrice(int price){
        this.price = price;
    }

    public String getModel(){
        return model;
    }

    public void setModel(String model){
        this.model = model;
    }
}


public class Enum {
    public static void main(String[] args) {
        
        Laptop lap = Laptop.Macbook; // single object..

        System.out.println(lap +" : "+ lap.getPrice());

        Laptop [] laps = Laptop.values();

        for(Laptop lappys : laps){
            System.out.println(lappys +" : "+ lappys.getPrice()+" : "+ lappys.getModel() +" : "+lappys.ordinal());
        }
        

        /*Status s = Status.Process; // where we are storing Run..

        System.out.println(s);

        
          // to get all values and also order... as per arrays we will get in order 0,1,2,3..
        Status[] ss = Status.values();

        for(Status a : ss){
            System.out.println(a+" : "+a.ordinal());
        } 

        // if else using enum

        if(s == Status.Run)
            System.out.println("All Good");
        else if(s == Status.Fail)
            System.out.println("Try Again");
        else if(s == Status.Success)
            System.out.println("Done");
        else
            System.out.println("Plz wait");
        

        // Switch case with Enum

        switch(s)
        {
            case Run:
                System.out.println("All Good");
                break;
            case Fail:
                System.out.println("Try Again");
                break;
            case Success:
                System.out.println("Done");
                break;
            case Process:
                System.out.println("Wait");
                break;
            default:
                System.out.println("Plz check your input..");
            

        }*/

        
    }
}
