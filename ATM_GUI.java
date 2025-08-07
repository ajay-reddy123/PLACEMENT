import javax.swing.*;
import java.awt.event.*;

public class ATM_GUI {
    private static float accountBalance = 5000f;
    private static int pinNumber = 12345;

    public static void main(String[] args) {
        JFrame frame = new JFrame("SBI ATM");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel pinLabel = new JLabel("Enter PIN:");
        pinLabel.setBounds(50, 30, 100, 30);
        frame.add(pinLabel);

        JPasswordField pinField = new JPasswordField();
        pinField.setBounds(150, 30, 150, 30);
        frame.add(pinField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(150, 70, 80, 30);
        frame.add(loginBtn);

        JTextArea resultArea = new JTextArea();
        resultArea.setBounds(50, 250, 280, 100);
        frame.add(resultArea);

        String[] actions = { "Select Option", "Credit", "Debit", "Check Balance", "Change PIN" };
        JComboBox<String> options = new JComboBox<>(actions);
        options.setBounds(50, 120, 250, 30);
        frame.add(options);

        JTextField amountField = new JTextField();
        amountField.setBounds(50, 160, 250, 30);
        amountField.setToolTipText("Enter Amount or New PIN");
        frame.add(amountField);

        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(150, 200, 80, 30);
        frame.add(submitBtn);

        loginBtn.addActionListener(e -> {
            String pinInput = new String(pinField.getPassword());
            if (pinInput.equals(String.valueOf(pinNumber))) {
                JOptionPane.showMessageDialog(frame, "PIN Verified. Choose an operation.");
            } else {
                JOptionPane.showMessageDialog(frame, "Incorrect PIN. Try again.");
            }
        });

        submitBtn.addActionListener(e -> {
            String pinInput = new String(pinField.getPassword());
            if (!pinInput.equals(String.valueOf(pinNumber))) {
                JOptionPane.showMessageDialog(frame, "Login First with correct PIN.");
                return;
            }

            int choice = options.getSelectedIndex();
            String amountText = amountField.getText();

            switch (choice) {
                case 1: // Credit
                    try {
                        float amt = Float.parseFloat(amountText);
                        accountBalance += amt;
                        resultArea.setText("Credited: ₹" + amt + "\nCurrent Balance: ₹" + accountBalance);
                    } catch (Exception ex) {
                        resultArea.setText("Enter valid amount.");
                    }
                    break;

                case 2: // Debit
                    try {
                        float amt = Float.parseFloat(amountText);
                        if (amt <= accountBalance) {
                            accountBalance -= amt;
                            resultArea.setText("Debited: ₹" + amt + "\nCurrent Balance: ₹" + accountBalance);
                        } else {
                            resultArea.setText("Insufficient Balance.");
                        }
                    } catch (Exception ex) {
                        resultArea.setText("Enter valid amount.");
                    }
                    break;

                case 3: // Check Balance
                    resultArea.setText("Current Balance: ₹" + accountBalance);
                    break;

                case 4: // Change PIN
                    try {
                        int newPin = Integer.parseInt(amountText);
                        pinNumber = newPin;
                        resultArea.setText("PIN Changed Successfully.");
                    } catch (Exception ex) {
                        resultArea.setText("Enter valid PIN.");
                    }
                    break;

                default:
                    resultArea.setText("Select a valid option.");
            }
        });

        frame.setVisible(true);
    }
}
