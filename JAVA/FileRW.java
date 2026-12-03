import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileRW {
    public static void main(String[] args) {
        String filepathR = "C:\\Users\\Abdul\\Desktop\\SEM1\\JAVA\\poem.txt";
        String filepathW = "C:\\Users\\Abdul\\Desktop\\SEM1\\JAVA\\txt.txt";
        String textContent = "Hello World\n";

        try (FileWriter fw = new FileWriter(filepathW);) {
            fw.write(textContent);
            fw.close();
            System.out.println("Written & closed");
        } catch (FileNotFoundException e) {
            System.err.println(e);
        } catch (IOException e) {
            System.err.println(e);
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filepathR));) {
            // String line;
            // while ((line = reader.readLine()) != null) {
            // System.out.println(line);
            // }
            // String line = reader.readAllAsString();
            // System.out.println(line);
            int line = reader.read();
            System.out.println(line);
            reader.close();
        } catch (FileNotFoundException e) {
            System.err.println(e);
        } catch (IOException e) {
            System.err.println(e);
        }
    }
}