import java.util.Scanner;

class MyRunnable implements Runnable {

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.err.println(e);
            }
            if (i == 5) {
                System.out.println("Times up!!");
                System.exit(0);
            }
        }
    }

}

public class learnThread {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("You have 5 seconds to enter your name: ");

        MyRunnable myRunnable = new MyRunnable();
        Thread thread = new Thread(myRunnable);
        thread.setDaemon(true);
        thread.start();
        System.out.println("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("Hello " + name);

        sc.close();
    }
}
