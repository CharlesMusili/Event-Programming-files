import javax.swing.*;
import java.awt.event.*;
import java.util.logging.*;

public class LoggingDemo {
    private static final Logger logger = Logger.getLogger(LoggingDemo.class.getName());

    public static void main(String[] args) {
        JFrame frame = new JFrame("Logging Example");
        JButton button = new JButton("Click Me");

        button.addActionListener(e -> {
            logger.info("Button clicked: " + e.getActionCommand());
        });

        frame.add(button);
        frame.setSize(200, 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}