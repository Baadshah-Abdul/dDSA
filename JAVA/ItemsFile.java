import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ItemsFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int uInput;
        // String filepath = "C:\\Users\\Abdul\\Desktop\\SEM1\\JAVA\\items.txt";
        String file = "items.txt";
        try (FileWriter writer = new FileWriter(file);) {
            System.out.println("Enter thr number of items: ");
            uInput = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter thr items: ");
            int i = 0;
            while (i < uInput) {
                String wLine = sc.nextLine();
                writer.write(wLine + "\n");
                i++;
            }
        } catch (FileNotFoundException e) {
            System.err.println(e);
        } catch (IOException e) {
            System.err.println(e);
        }
        sc.close();

        try (BufferedReader reader = new BufferedReader(new FileReader(file));) {
            String rLine;
            int i = 1;
            while ((rLine = reader.readLine()) != null) {
                System.out.println(i + " : " + rLine);
                i++;
            }

        } catch (FileNotFoundException e) {
            System.err.println(e);
        } catch (IOException e) {
            System.err.println(e);
        }

        File filepath = new File(file);
        System.out.println(filepath.getAbsolutePath());
        System.out.println(filepath.length());
    }
}
