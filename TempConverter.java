import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TempConverter extends JFrame {
    private JTextField inputField = new JTextField(10);
    private JComboBox<String> convertFrom = new JComboBox<>(new String[]{"Celsius", "Fahrenheit"});
    private JButton convertButton = new JButton("Convert");
    private JLabel resultLabel = new JLabel("Result: ");

    public TempConverter() {
        setTitle("Temperature Converter");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new FlowLayout());
        add(new JLabel("Enter Temperature:"));
        add(inputField);
        add(convertFrom);
        add(convertButton);
        add(resultLabel);

        convertButton.addActionListener(e -> convert());

        setVisible(true);
    }

    private void convert() {
        try {
            double inputTemp = Double.parseDouble(inputField.getText());
            String from = (String) convertFrom.getSelectedItem();
            double result;

            if (from.equals("Celsius")) {
                result = (inputTemp * 9 / 5) + 32;
                resultLabel.setText("Result: " + result + " °F");
            } else {
                result = (inputTemp - 32) * 5 / 9;
                resultLabel.setText("Result: " + result + " °C");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TempConverter::new);
    }
}
