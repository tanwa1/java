package multiThreadCalc;

public class calculationClass implements Runnable{
    public void run(){
        int num, sum = 0;
        System.err.println(" Started!");
        num = (int) (Math.random() * 100);
        for (int i = 0; i < num; i++) {
            sum+=i;
        }
        System.err.println( ": sum (0 to "+ num + "): " + sum);
        System.err.println( "done!");

    }
}
