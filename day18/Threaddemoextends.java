package day18;

public class Threaddemoextends {
    public static void main(String[] args) {
        System.out.println(Thread.currentThread().getName()); //shows currently which thread is running (here main thread is running)
        /* creating threads in jaa
            1.Extending the thread class
            2.Implementing the Runnable interface */
        MyThread m = new MyThread(); //creating an object for thread class
        m.start(); //to run the run() method we need to run it using start();
        m.display();
    }
    
}
class MyThread extends Thread{
    /*run is a default mehthod in java it is an abstract method so we need to declare it as public because we cant implement anything
    inside abstract method so we need to declare it as public*/ 
    public void run(){  //we cant create return type for the run method default void 
         for(int i=0;i<5;i++){
            System.out.println(i);
         }
    }
    public void display(){
        for(int i=2;i<=10;i+=2){
            System.out.println(i);
        }
    }
}

//the process execution cannot be predicted by us it depends on the cpu in the multithreading
