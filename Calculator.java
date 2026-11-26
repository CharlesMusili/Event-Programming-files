import javax.swing.*;
import java.awt.event.*;

public class Calculator {
    private JButton addButton = new JButton("Add");
    private JTextField input1 = new JTextField();
    private JTextField input2 = new JTextField();
    private JLabel resultLabel = new JLabel("Result");

    public Calculator() {
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int a = Integer.parseInt(input1.getText());
                int b = Integer.parseInt(input2.getText());
                resultLabel.setText(String.valueOf(a + b));
            }
        });
    }

    // Getters for testing
    public JButton getAddButton() { return addButton; }
    public JTextField getInput1() { return input1; }
    public JTextField getInput2() { return input2; }
    public JLabel getResultLabel() { return resultLabel; }
}