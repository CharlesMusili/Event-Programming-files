import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonClickExample {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Event Example");
        JButton button = new JButton("Click Me");

        // 1. Create an EventListener (anonymous inner class)
        ActionListener listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { // e is the EventObject
                // 3. The listener processes the event
                System.out.println("Button was clicked!");
                System.out.println("Source: " + e.getSource());
            }
        };

        // 2. Register the listener with the event source (the button)
        button.addActionListener(listener);

        // Standard JFrame setup
        frame.getContentPane().add(button);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}