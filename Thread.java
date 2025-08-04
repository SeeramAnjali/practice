
    class DemoThread extends Thread{
        public void run(){
            try {
                System.out.println("Thread running..");
                Thread.sleep(1000);
                System.out.println("Thread awake..");


            } catch (InterruptedException e) {
                System.out.println("Thread interrupted");
            }
        }
        public static void main(String[] args) {
            DemoThread t= new DemoThread();
            System.out.println("Thread created");
            t.start();
            System.out.println("thread started");






            try {
                t.join(); // Wait for the thread to finish
                System.out.println("Thread has finished execution");
            } catch (InterruptedException e) {
                System.out.println("Main thread interrupted");
            }
            System.out.println("main thhread ends");
        }
    }
    
