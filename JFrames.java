import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class NestedPanelsDemo {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Create the main application window (top-level container)
            JFrame frame = new JFrame("Nested Panels Demo");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 400);

            // Create a parent panel with BorderLayout
            JPanel parentPanel = new JPanel(new BorderLayout());
            parentPanel.setBackground(Color.LIGHT_GRAY);

            // Create a child panel for buttons using FlowLayout
            JPanel buttonPanel = new JPanel(new FlowLayout());
            buttonPanel.setBackground(Color.GREEN);
            buttonPanel.add(new JButton("Button 1"));
            buttonPanel.add(new JButton("Button 2"));

            // Create another child panel for the main display area
            JPanel contentPanel = new JPanel();
            contentPanel.setBackground(Color.CYAN);
            contentPanel.setPreferredSize(new Dimension(500, 300));

            // Nest the child panels inside the parent panel
            parentPanel.add(buttonPanel, BorderLayout.NORTH);
            parentPanel.add(contentPanel, BorderLayout.CENTER);

            // Add the parent panel to the frame's content pane
            frame.add(parentPanel);
            frame.setLocationRelativeTo(null); // Center the frame on the screen
            frame.setVisible(true);
        });
    }