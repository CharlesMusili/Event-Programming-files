import javax.swing.*;
import java.awt.*;

public class NestedPanelsDemo extends JFrame {

    public NestedPanelsDemo() {
        super("Login Screen with Nested Panels");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Use BorderLayout for the main frame's content pane.
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        // 1. Create a header panel with a FlowLayout.
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        headerPanel.add(new JLabel("Welcome! Please log in."));

        // 2. Create a form panel using a GridLayout for labels and text fields.
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        formPanel.add(new JLabel("Username:"));
        formPanel.add(new JTextField(15));
        formPanel.add(new JLabel("Password:"));
        formPanel.add(new JPasswordField(15));

        // 3. Create a buttons panel with a FlowLayout.
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(new JButton("Login"));
        buttonPanel.add(new JButton("Cancel"));

        // 4. Nest the panels into the main frame.
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Add the main panel to the frame.
        this.add(mainPanel);
        
        this.pack(); // Size the frame based on its contents.
        this.setLocationRelativeTo(null); // Center the frame on the screen.
    }

    public static void main(String[] args) {
        // Use EventQueue.invokeLater for thread safety in Swing apps.
        SwingUtilities.invokeLater(() -> {
            new NestedPanelsDemo().setVisible(true);
        });
    }
}

 