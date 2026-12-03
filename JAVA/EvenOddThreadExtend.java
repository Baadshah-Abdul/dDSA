public class EvenOddThreadExtend {

    static public class EvenThread extends Thread {

        @Override
        public void run() {
            for (int i = 0; i < 21; i++) {
                if ((i % 2) == 0) {
                    System.out.println("EvenThread " + i + " " + currentThread().getName());
                }
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    System.err.println(e);
                }
            }
        }
    }

    static public class OddThread extends Thread {

        @Override
        public void run() {
            for (int i = 1; i < 21; i++) {
                if ((i % 2) != 0) {
                    System.out.println("OddThread " + i + " " + currentThread().getName());
                }
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    System.err.println(e);

                }
            }
        }
    }

    public static void main(String[] args) {

        EvenThread even = new EvenThread();
        OddThread odd = new OddThread();

        even.start();
        odd.start();

        try {
            even.join();
            odd.join();
        } catch (InterruptedException e) {
            System.err.println(e);
        }

        System.out.println("All threads finished");
    }
}
