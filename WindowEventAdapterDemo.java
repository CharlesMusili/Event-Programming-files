import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class WindowEventAdapterDemo {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Window Event Adapter Demo");
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); // Handle closing manually
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.out.println("Window closing requested via adapter!");
                int result = JOptionPane.showConfirmDialog(e.getWindow(), "Are you sure you want to exit?", "Exit Confirmation", JOptionPane.YES_NO_OPTION);
                if (result == JOptionPane.YES_OPTION) {
                    e.getWindow().dispose();
                }
            }

            @Override
            public void windowIconified(WindowEvent e) {
                System.out.println("Window minimized via adapter!");
            }
        });
        frame.setSize(400, 300);
        frame.setVisible(true);
    }
}