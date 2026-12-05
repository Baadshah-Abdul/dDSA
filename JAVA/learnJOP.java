import javax.swing.JOptionPane;

public class learnJOP {

    public static void main(String[] args) {

        // String question = "Will you Enter your nam?";
        // int answer = JOptionPane.showConfirmDialog(null, question);

        // if (answer == 0) {
        //     String name = JOptionPane.showInputDialog(null, "What is your name:  ");

        //     String message = "Hello " + name;
        //     JOptionPane.showMessageDialog(null, message);
        // }

        String[] options =  { "Non-veg", "Veg"};
        int choice = JOptionPane.showOptionDialog(null,"What would you like to eat",  "meals", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, 1);

        System.out.println(choice);
    }
}
