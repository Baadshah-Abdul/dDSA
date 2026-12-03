
class MyRunnable implements Runnable {
    private final String text;

    MyRunnable(String text) {
        this.text = text;
    }

    @Override
    public void run() {
        for (int i = 0; i <= 5; i++) {
            try {
                Thread.sleep(1000);
                System.out.println(text);
            } catch (InterruptedException e) {
                System.err.println("Thread Interuppted");
            }
        }
    }
}

public class learnMultiThread {

    public static void main(String[] args) {

        Thread thread1 = new Thread(new MyRunnable("ping"));
        Thread thread2 = new Thread(new MyRunnable("pong"));

        System.out.println("GAME START!!");

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.err.println(e);
        }

        System.out.println("GAME OVER! ");
    }
}
