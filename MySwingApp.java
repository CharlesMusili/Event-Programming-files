 import javax.swing.JButton;
    import javax.swing.JFrame;
    import javax.swing.JLabel;
    import javax.swing.JPanel;
    import java.awt.BorderLayout;
    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;

    public class MySwingApp {
        public static void main(String[] args) {
            JFrame frame = new JFrame("My First Swing Application");
            frame.setSize(400, 300);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel panel = new JPanel();
            JLabel label = new JLabel("Click the button!");
            JButton button = new JButton("Click Me");

            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    label.setText("Button clicked!");
                }
            });

            panel.add(label);
            panel.add(button);
            frame.add(panel, BorderLayout.CENTER);

            frame.setVisible(true);
        }
    }