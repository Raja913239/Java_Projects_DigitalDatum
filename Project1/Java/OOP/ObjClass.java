package Java.OOP;

/*
    // every class in java inheritance from Object class..
    // ObjClass extends from Object 
      public class ObjClass extends Object{
        main(){
        }
      }
        object class has some many methods which we can override as per requirement ..
*/

class A{
  String name;
  int id;

  @Override
  public String toString(){
    return name +" : "+id;
  }

  @Override
 public boolean equals(Object o){
  // return condition to check 2 objects are same..
 }

 @Override
 public int hashcode(){
  // to generate a hashcode of this class...
 }


}

public class ObjClass {
  public static void main(String [] args){
    A obj = new A();
    obj.name = "Ravi";
    obj.id = 9999;

    A obj1 = new A();
    obj1.name = "Ravi";
    obj1.id = 9999;

    System.out.println(obj); 
    //System.out.println(obj.toString()); // when we try to call obj it will call obj.toString() default 
    // it will return class name+@+hexadecimal of hashcode.
    System.out.println(obj.hashCode());

    System.out.println(obj1); 
  
    System.out.println(obj1.hashCode());

    System.out.println(obj == obj1);
    System.out.println(obj.equals(obj1));
    
  }

    
}
