import javax.swing.*;
import java.awt.*;

public class test {

    private JPanel panel;
    public test() {
        panel = new JPanel();
        panel.add(new JLabel("Ciao!"));
    }
    public static void main(String[] args) {
        JFrame frame = new JFrame("test");
        frame.setContentPane(new test().panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
        frame.setTitle("Registrazione");
    }
}
