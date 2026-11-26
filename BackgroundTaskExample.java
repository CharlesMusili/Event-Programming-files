import javax.swing.*;
    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;
    import java.util.List;

    public class BackgroundTaskExample extends JFrame {

        private JTextArea outputArea;
        private JButton startButton;

        public BackgroundTaskExample() {
            setTitle("SwingWorker Example");
            setSize(400, 300);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);

            outputArea = new JTextArea();
            outputArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(outputArea);

            startButton = new JButton("Start Background Task");
            startButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    startBackgroundTask();
                }
            });

            JPanel panel = new JPanel();
            panel.add(startButton);

            add(scrollPane, "Center");
            add(panel, "South");
        }

        private void startBackgroundTask() {
            startButton.setEnabled(false); // Disable button during task

            SwingWorker<String, Integer> worker = new SwingWorker<String, Integer>() {
                @Override
                protected String doInBackground() throws Exception {
                    // Simulate a long-running task
                    for (int i = 0; i < 10; i++) {
                        Thread.sleep(500); // Simulate work
                        publish(i); // Publish interim results
                    }
                    return "Task Completed!"; // Return final result
                }

                @Override
                protected void process(List<Integer> chunks) {
                    // Update UI with interim results on the Event Dispatch Thread
                    for (Integer progress : chunks) {
                        outputArea.append("Progress: " + progress + "\n");
                    }
                }

                @Override
                protected void done() {
                    // Update UI with final result or handle exceptions on the Event Dispatch Thread
                    try {
                        String result = get(); // Get the final result from doInBackground()
                        outputArea.append(result + "\n");
                    } catch (Exception e) {
                        outputArea.append("Error: " + e.getMessage() + "\n");
                    } finally {
                        startButton.setEnabled(true); // Re-enable button
                    }
                }
            };

            worker.execute(); // Start the background task
        }

        public static void main(String[] args) {
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    new BackgroundTaskExample().setVisible(true);
                }
            });
        }
    }