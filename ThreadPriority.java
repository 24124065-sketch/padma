class MyThread extends Thread {
   public MyThread(String name) {
        super(name);   // Set thread name
    }
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() 
                               + " - Priority: " 
                              + Thread.currentThread().getPriority()
                              + " - Count: " + i);
        }
    }
}

public class ThreadPriority {
    public static void main(String[] args) {
        MyThread t1 = new MyThread("Low Priority Thread");
        MyThread t2 = new MyThread("Normal Priority Thread");
        MyThread t3 = new MyThread("High Priority Thread");
        // Set priorities
        t1.setPriority(1);   // Minimum priority
        t2.setPriority(5);   // Normal priority
        t3.setPriority(10);  // Maximum priority
        t1.start();
        t2.start();
        t3.start();
    }
}