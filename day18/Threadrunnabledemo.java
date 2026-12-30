package day18;

public class Threadrunnabledemo {
    public static void main(String[] args) {
        mythread m = new mythread();
        Thread t1 = new Thread(m); //to run the run() method inside the class thread implemented using runnable
        t1.start();
    }
    
}
class mythread implements Runnable{
    public void run(){
        System.out.println("hello");
    }
}
