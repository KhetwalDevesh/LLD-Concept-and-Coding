package MultithreadingInJava.Semaphores;

import java.util.concurrent.Semaphore;

public class FizzBuzz {
    int n;
    private Semaphore numberSemaphore;
    private Semaphore fizzSemaphore;
    private Semaphore buzzSemaphore;
    private Semaphore fizzbuzzSemaphore;

    public FizzBuzz(int n){
        this.n = n;
        this.numberSemaphore = new Semaphore(1);
        this.fizzSemaphore = new Semaphore(0);
        this.buzzSemaphore = new Semaphore(0);
        this.fizzbuzzSemaphore = new Semaphore(0);
    }

    public void number() throws InterruptedException{
         for(int i=1;i<=n;i++){
            numberSemaphore.acquire();
            if(i%3==0 && i%5==0){
                fizzbuzzSemaphore.release();
            } else if(i%3==0){
                fizzSemaphore.release();
            } else if(i%5==0){
                buzzSemaphore.release();
            } else{
                System.out.println(i);
                numberSemaphore.release();
            }
         }
    }

    public void fizz() throws InterruptedException{
        for(int i=3;i<=n;i+=3){
            fizzSemaphore.acquire();
            System.out.println("fizz");
            numberSemaphore.release();
         }
    }

    public void buzz() throws InterruptedException{
       for(int i=5;i<=n;i+=5){
            buzzSemaphore.acquire();
            System.out.println("buzz");
            numberSemaphore.release();
         }
    }

    public void fizzbuzz() throws InterruptedException{
        for(int i=15;i<=n;i+=15){
            fizzbuzzSemaphore.acquire();
            System.out.println("fizzbuzz");
            numberSemaphore.release();
         }
    }

    public static void main(String args[]){
        FizzBuzz obj = new FizzBuzz(15);
        Thread t1 = new Thread(() -> {
            try{
                obj.number();
            } catch(Exception e){

            }
        }
        );

        Thread t2 = new Thread(() -> {
            try{
                obj.fizz();
            } catch(Exception e){

            }
        }
        );

        Thread t3 = new Thread(() -> {
            try{
                obj.buzz();
            } catch(Exception e){

            }
        }
        );

        Thread t4 = new Thread(() -> {
            try{
                obj.fizzbuzz();
            } catch(Exception e){

            }
        }
        );

        t1.start();
        t2.start();
        t3.start();
        t4.start();
    }
}
