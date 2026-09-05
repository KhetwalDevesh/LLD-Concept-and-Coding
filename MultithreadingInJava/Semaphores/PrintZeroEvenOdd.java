package MultithreadingInJava.Semaphores;

import java.util.concurrent.Semaphore;
import java.util.function.IntConsumer;


public class PrintZeroEvenOdd {
    private int n;
    private Semaphore zeroSemaphore;
    private Semaphore oddSemaphore;
    private Semaphore evenSemaphore;

    public PrintZeroEvenOdd(int n){
        this.n = n;
        zeroSemaphore = new Semaphore(1);
        oddSemaphore = new Semaphore(0);
        evenSemaphore = new Semaphore(0);
    }

    public void zero(IntConsumer printNumber) throws InterruptedException{
    // boolean isOdd = true;
    for(int i=1;i<=n/2;i++){
        zeroSemaphore.acquire(); // Acquire permit to print "0"
        printNumber.accept(0); // Print 0
        // if(isOdd){
        //     oddSemaphore.release(); // Allow odd numbers to be printed next
        // } else {
        //     evenSemaphore.release(); // Allow even numbers to be printed next
        // }
        // isOdd = !isOdd;
        oddSemaphore.release();
    }
}

public void even(IntConsumer printNumber) throws InterruptedException{
    for(int i=2;i<=n;i+=2){
        evenSemaphore.acquire();
        printNumber.accept(i);
        zeroSemaphore.release();
    }
}

public void odd(IntConsumer printNumber) throws InterruptedException{
    for(int i=1;i<=n;i+=2){
        oddSemaphore.acquire();
        printNumber.accept(i);
        evenSemaphore.release();
    }
}

    public static void main(String[] args) {
        PrintZeroEvenOdd obj = new PrintZeroEvenOdd(10);
        IntConsumer printer = System.out::print;
        Thread t1 = new Thread(() -> {
            try
            {
                obj.zero(printer);
            } catch(Exception e){

            }
        });

        Thread t2 = new Thread(() -> {
            try
            {
                obj.even(printer);
            } catch(Exception e){

            }
        });

        Thread t3 = new Thread(() -> {
            try
            {
                obj.odd(printer);
            } catch(Exception e){

            }
        });

        t1.start();
        t2.start();
        t3.start();
    }
}
