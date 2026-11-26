import javax.swing.*;
import java.awt.event.*;

public class MultipleListenersDemo {
    public static void main(String[] args) {
        // Create the frame and component
        JFrame frame = new JFrame("Multiple Listeners Demo");
        JButton button = new JButton("Click or Hover");

        // 1. Add an ActionListener (e.g., for a click)
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Action: The button was clicked!");
            }
        });

        // 2. Add a MouseListener (e.g., for hovering)
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                System.out.println("Mouse: The mouse entered the button.");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                System.out.println("Mouse: The mouse exited the button.");
            }
        });

        // Add the button to the frame and display
        frame.getContentPane().add(button);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

