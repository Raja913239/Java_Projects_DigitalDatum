package Java.OOP1;


/*
Thread is a lightweight process
we can create thread in java by two ways
1. By extending Thread class
2. By implementing Runnable interface

we can create thread by extending Thread class 
but we can't extend any other class because java doesn't support multiple inheritance. 
So, we can create thread by implementing Runnable interface. We can implement multiple interfaces in a class.

we can use anonymous class to create thread. We can also use lambda expression to create thread.


*/

// class A extends Thread
// {
//     public void run(){
//         for(int i =0; i<=10;i++){
//             System.out.println("Hi");
//             try {
//                 Thread.sleep(10); // wait or sleep for 10 milliseconds.. Checked Exception 
//             } catch (InterruptedException ex) { ex.printStackTrace(); }

//         }
//     }

// }
// class B extends Thread
// {
//     public void run(){
//         for(int i =0; i<=10;i++){
//             System.out.println("Hello");
//             try {
//                 Thread.sleep(10);
//             } catch (InterruptedException ex) { ex.printStackTrace(); }
//         }
//     }
// }
// class A implements Runnable // implements Runnable interface
// {
//     public void run(){
//         for(int i =0; i<=5;i++){
//             System.out.println("Hi");
//             try {
//                 Thread.sleep(10); // wait or sleep for 10 milliseconds.. Checked Exception 
//             } catch (InterruptedException ex) { ex.printStackTrace(); }

//         }
//     }

// }

// class B implements Runnable // implements Runnable interface
// {
//     public void run(){
//         for(int i =0; i<=5;i++){
//             System.out.println("Hello");
//             try {
//                 Thread.sleep(10);
//             } catch (InterruptedException ex) { ex.printStackTrace(); }
//         }
//     }
// }

class Counter{
    int count;
    // public void increment(){ // not synchronized method, so it can be accessed by multiple threads at the same time
    //     count++;
    // }
     public synchronized void increment(){ // synchronized method, so it can be accessed by only one thread at a time
        count++;
    }
}

public class Threadss {
    public static void main(String[] args) throws InterruptedException {
        // Runnable obj1 = new A(); // Runnable reference of class A object
        // Runnable obj2 = new B(); // Runnable reference of class B object

        // Thread t1 = new Thread(obj1);
        // Thread t2 = new Thread(obj2);

        // t1.start();
        // t2.start();

        // Anonymous class
        // Runnable obj1 = new Runnable(){
        //     public void run(){
        //         for(int i =0; i<=5;i++){
        //             System.out.println("Hi");
        //             try {
        //                 Thread.sleep(10);
        //             } catch (InterruptedException ex) { ex.printStackTrace(); }
        //         }
        //     }
        // };
        // Runnable obj2 = new Runnable(){
        //     public void run(){
        //         for(int i =0; i<=5;i++){
        //             System.out.println("Hello");
        //             try {
        //                 Thread.sleep(10);
        //             } catch (InterruptedException ex) { ex.printStackTrace(); }
        //         }
        //     }
        // };

        // Thread t1 = new Thread(obj1);
        // Thread t2 = new Thread(obj2);

        // t1.start();
        // t2.start();

        // Lambda Expression
        // 
        

        // Runnable obj1 = () ->{
        //         for(int i =0; i<=5;i++){
                    
        //         }
        // };
        // Runnable obj2 = () -> {
        //         for(int i =0; i<=5;i++){
                    
        //         }
        // };

        // Thread t1 = new Thread(obj1);
        // Thread t2 = new Thread(obj2);

        // t1.start();
        // t2.start();

        // Race Condition
        // if two threads are trying to access the same resource at the same time, 
        // it can lead to inconsistent results. This is called race condition.
        Counter c = new Counter();
        Runnable obj1 = () ->{
                for(int i =0; i<1000;i++){
                    c.increment();
                }
        };
        Runnable obj2 = () -> {
                for(int i =0; i<1000;i++){
                    c.increment();
                }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        t1.join(); // wait for t1 to finish before proceeding
        t2.join();

        System.out.println(c.count); // 2000 but it will not print 2000 because of race condition.

    }
    
}
