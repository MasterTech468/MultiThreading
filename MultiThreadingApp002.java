
package multithreadingapp002;

import java.util.logging.Level;
import java.util.logging.Logger;
import multithreadingapp002.myThread.myThread;

public class MultiThreadingApp002 {
    public static void main(String[] args){
       Thread t1 = new Thread(new myThread("Ping"));
       Thread t2 = new Thread(new myThread("Pong"));
       
       System.out.println("Game Start!!");
        
       
       t1.start();
       t2.start();
       
       try {
            t1.join();
            t2.join();
            
        } catch (InterruptedException ex) {
            Logger.getLogger(MultiThreadingApp002.class.getName()).log(Level.SEVERE, null, ex);
        }
       System.out.println("Game Over!!");
       
    }
    
}
