package multiThreadCalc;

public class multithreadCalculation {
    public static void main ( String[] args){
       Runnable calc= new calculationClass();

       Thread thread1 = new Thread(calc, "Calculation 1");

        thread1.start();
    }
}
