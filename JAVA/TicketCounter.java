import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TicketCounter implements Runnable {

    private final int totalPassengers = 4;

    private int counterName;

    TicketCounter(int counterName) {
        this.counterName = counterName;
    }

    @Override
    public void run() {

        File file = new File("Counter-" + counterName + ".log");
        try (FileWriter writer = new FileWriter(file);) {
            for (int i = 1; i <= totalPassengers; i++) {
                writer.write("Counter-" + counterName + " serving passenger : " + i + "\n");
                System.out.println("Counter-" + counterName + " serving passenger " + i);

                Thread.sleep(500);
            }
        } catch (IOException e) {
            System.err.println(e);
        } catch (InterruptedException e) {
            System.err.println(e);
        }

    }

    public static void main(String[] args) {
        Thread thread1 = new Thread(new TicketCounter(1));
        Thread thread2 = new Thread(new TicketCounter(2));
        Thread thread3 = new Thread(new TicketCounter(3));

        System.out.println("Thread 1 state: " + thread1.getState());
        System.out.println("Thread 2 state: " + thread2.getState());
        System.out.println("Thread 3 state: " + thread3.getState());

        thread1.start();
        thread2.start();
        thread3.start();

        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }
        System.out.println("Thread 1 state: " + thread1.getState());
        System.out.println("Thread 2 state: " + thread2.getState());
        System.out.println("Thread 3 state: " + thread3.getState());
    }
}
