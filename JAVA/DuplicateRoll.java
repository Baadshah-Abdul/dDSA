import java.util.*;

public class DuplicateRoll {
    public static void main(String[] args) {
        Set<Integer> rollNum = new HashSet<>();
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 8; i++) {
            System.out.print("Enter roll number " + i + ": ");
            int roll = sc.nextInt();

            boolean isAccepted = rollNum.add(roll);
            if (isAccepted) {
                System.out.println("Accepted ");
            } else {
                System.out.println("Duplicate ");
            }
        }
        System.out.println("Unique roll numbers entered: " + rollNum.size());
        System.out.println("Set: " + rollNum);
        sc.close();
    }
}
