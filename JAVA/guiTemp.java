import javax.swing.JOptionPane;

public class guiTemp {
    public static void main(String[] args) {
        String Celcius = JOptionPane.showInputDialog("Enter Temperature in celcuis: ");

        double c = Double.parseDouble(Celcius);

        double f = c * (9/5) + 32;

        JOptionPane.showMessageDialog(null, "Temp i Farenheit: " + f);

        String table = "";
        for (int i = 1; i <= 10; i++) {
            int n = 2;
            table = table + n + " x " + i + " = " + (n * i) + "\n";
        }
        JOptionPane.showMessageDialog(null, table);
    }
}
