package multiThreadGetState;

public class stateThread implements Runnable{
    public void run(){
        try{
            System.out.println( "This is a thread...");
            Thread.sleep(5000);

        }
        catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
