
package multithreadingapp002.myThread;

import java.util.logging.Level;
import java.util.logging.Logger;

public class myThread implements Runnable{
    private final String text;
    public myThread(String text) {
       this.text = text;
    }
     
    @Override
    public void run() {
        for(int i =1; i<=5;i++){
            try {
                Thread.sleep(1000);
               // System.out.println(Thread.currentThread().getName()+"\t"+i);
               System.out.println(text);
            } catch (InterruptedException ex) {
               System.err.println(ex.getMessage());
            }
        }
    }
    
}
