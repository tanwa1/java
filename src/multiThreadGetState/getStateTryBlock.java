package multiThreadGetState;

public class getStateTryBlock {

    public static void main (String[] args) {
        Runnable st = new stateThread();
        Thread thread1 = new Thread(st, "thread before start");

        System.out.println("thread before start(): " + thread1.getState());

        thread1.start();

        System.out.println("thread after start(): " + thread1.getState());

        try{
            Thread.sleep(1000);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("thread after 1s: "+ thread1.getState());
    }
}
