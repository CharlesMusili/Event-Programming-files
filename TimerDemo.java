import javax.swing.*;
import java.awt.event.*;
public class TimerDemo {
    public static void main(String[] args) {
        JLabel label = new JLabel("0");
        JFrame frame = new JFrame("Timer Example");
        frame.add(label);
        frame.setSize(200, 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Timer updates label every second
        Timer timer = new Timer(1000, new ActionListener() {
            int count = 0;
            @Override
            public void actionPerformed(ActionEvent e) {
                label.setText(String.valueOf(++count));
            }
        });
        timer.start();
    }
}