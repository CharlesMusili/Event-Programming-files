import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;
    import javax.swing.JButton;
    import javax.swing.JFrame;
    import javax.swing.JPanel;

    public class MyButtonHandler extends JFrame implements ActionListener {
        private JButton myButton;

        public MyButtonHandler() {
            setTitle("Button Click Example");
            setSize(300, 200);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JPanel panel = new JPanel();
            myButton = new JButton("Click Me");
            panel.add(myButton);
            add(panel);

            // Register the ActionListener with the button
            myButton.addActionListener(this); 

            setVisible(true);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            // This method is called when the button is clicked
            if (e.getSource() == myButton) {
                System.out.println("Button clicked!");
                // Add your desired actions here
            }
        }

        public static void main(String[] args) {
            new MyButtonHandler();
        }
    }