package DesignPatterns.Creational.Singleton;

public class Main implements Runnable {
    public void run(){
        Logger logger = Logger.getInstance();
        logger.log("Thread " + Thread.currentThread().getName() + " got instance: " + logger.hashCode());
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new Main(), "T1");
        Thread t2 = new Thread(new Main(), "T2");
        Thread t3 = new Thread(new Main(), "T3");
        t1.start(); t2.start(); t3.start();
        t1.join(); t2.join(); t3.join();
    }
}
