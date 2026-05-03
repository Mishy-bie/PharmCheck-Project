import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PharmCheckGUI extends JFrame {
    private JTextField licenseField, batchField, expiryField;
    private JTextArea outputArea;

    public PharmCheckGUI() {
        setTitle("PharmCheck Kenya - Verification Dashboard");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // UI Components
        add(new JLabel("PPB License (e.g., PPB/RET/12345):"));
        licenseField = new JTextField(20);
        add(licenseField);

        add(new JLabel("Batch Number (e.g., AB123456XY):"));
        batchField = new JTextField(20);
        add(batchField);

        add(new JLabel("Expiry Date (DD-MM-YYYY):"));
        expiryField = new JTextField(20);
        add(expiryField);

        JButton verifyBtn = new JButton("Run Safety Verification");
        add(verifyBtn);

        outputArea = new JTextArea(10, 40);
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea));

        // Button Action
        verifyBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                runSystemCheck();
            }
        });
    }

    private void runSystemCheck() {
        String license = licenseField.getText();
        String batch = batchField.getText();
        String expiry = expiryField.getText();

        // 1. REGEX INTEGRATION
        if (!license.matches("^PPB/(RET|WHL)/\\d{4,6}$")) {
            outputArea.append("REGEX ALERT: Invalid License Format!\n");
            return;
        }

        outputArea.append("License Verified: " + license + "\n");

        // 2. MULTITHREADING INTEGRATION (Your existing code)
        BatchSecure securityThread = new BatchSecure(batch); // From your previous code
        ExpiryCheck expiryThread = new ExpiryCheck(expiry);  // From your previous code
        
        securityThread.start();
        expiryThread.start();

        outputArea.append("Background threads started for batch: " + batch + "\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PharmCheckGUI().setVisible(true);
        });
    }
}