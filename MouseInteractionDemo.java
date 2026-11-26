import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class MouseInteractionDemo extends JFrame implements MouseListener {

    private JLabel statusLabel;

    public MouseInteractionDemo() {
        setTitle("Mouse Listener Demo");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); // Simple layout for demonstration

        statusLabel = new JLabel("No mouse event detected.");
        statusLabel.setBounds(50, 50, 300, 20);
        add(statusLabel);

        // Add MouseListener to the frame itself
        addMouseListener(this);

        setVisible(true);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        statusLabel.setText("Mouse Clicked at: (" + e.getX() + ", " + e.getY() + ")");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        statusLabel.setText("Mouse Pressed at: (" + e.getX() + ", " + e.getY() + ")");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        statusLabel.setText("Mouse Released at: (" + e.getX() + ", " + e.getY() + ")");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        statusLabel.setText("Mouse Entered the frame.");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        statusLabel.setText("Mouse Exited the frame.");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MouseInteractionDemo::new);
    }
}