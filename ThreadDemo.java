
    class DemoThread extends Thread{
        public void run(){
           for(int i=0;i<5;i++){
            System.out.println("thread 1");

           
           try {
            Thread.sleep(1000);

               
           } catch (Exception e) {
           }
        }
           
    }
}
class DemoThread2 extends  Thread{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("thread 2");
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
            }
        }
    }
}
public class ThreadDemo {
    public static void main(String[] args) {
        DemoThread t1 = new DemoThread();
        DemoThread2 t2 = new DemoThread2();
        
        t1.start();
        t2.start();
        
        try {
            t1.join(); // Wait for thread 1 to finish
            t2.join(); // Wait for thread 2 to finish
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println("Both threads have finished execution");
    }
}
