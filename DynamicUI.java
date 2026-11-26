import javax.swing.*;
import java.awt.event.*;

public class DynamicUI {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Dynamic UI Updates");
        JTextField inputField = new JTextField(20);
        JLabel outputLabel = new JLabel("Type something...");

        // Update label as user types
        inputField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                outputLabel.setText("You typed: " + inputField.getText());
            }
        });

        frame.setLayout(new java.awt.FlowLayout());
        frame.add(inputField);
        frame.add(outputLabel);

        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}