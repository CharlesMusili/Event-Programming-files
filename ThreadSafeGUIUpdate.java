import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ThreadSafeGUIUpdate {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Thread Safe GUI Update");
            JLabel label = new JLabel("Initial Text");
            JButton button = new JButton("Start Background Task");

            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    new Thread(() -> {
                        // Simulate a long-running task
                        try {
                            Thread.sleep(3000); // 3 seconds
                        } catch (InterruptedException ex) {
                            Thread.currentThread().interrupt();
                        }

                        // Update the GUI safely using invokeLater()
                        SwingUtilities.invokeLater(() -> {
                            label.setText("Text updated from background thread!");
                        });
                    }).start();
                }
            });

            frame.add(label);
            frame.add(button, "South");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setVisible(true);
        });
    }
}