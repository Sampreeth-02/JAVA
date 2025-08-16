import javax.swing.*;
import java.awt.*;

public class ArithmeticCalculatorFrame {
    public static void main(String[] args) {
        // Create a new JFrame
        JFrame frame = new JFrame("Arithmetic Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a panel for the calculator
        JPanel calculatorPanel = new JPanel();
        calculatorPanel.setLayout(new BorderLayout());

        // Create a panel for the input fields
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(2, 2));

        // Create input fields for numbers
        JTextField num1Field = new JTextField(10);
        JTextField num2Field = new JTextField(10);

        // Create labels for input fields
        JLabel num1Label = new JLabel("Number 1:");
        JLabel num2Label = new JLabel("Number 2:");

        // Add input fields and labels to the input panel
        inputPanel.add(num1Label);
        inputPanel.add(num1Field);
        inputPanel.add(num2Label);
        inputPanel.add(num2Field);

        // Create a panel for the operation buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 4));

        // Create buttons for arithmetic operations
        JButton addButton = new JButton("+");
        JButton subtractButton = new JButton("-");
        JButton multiplyButton = new JButton("*");
        JButton divideButton = new JButton("/");

        // Add buttons to the button panel
        buttonPanel.add(addButton);
        buttonPanel.add(subtractButton);
        buttonPanel.add(multiplyButton);
        buttonPanel.add(divideButton);

        // Create a panel for the result
        JPanel resultPanel = new JPanel();
        resultPanel.setLayout(new FlowLayout());

        // Create a label for the result
        JLabel resultLabel = new JLabel("Result:");

        // Create a text field for the result
        JTextField resultField = new JTextField(10);

        // Add label and text field to the result panel
        resultPanel.add(resultLabel);
        resultPanel.add(resultField);

        // Add panels to the calculator panel
        calculatorPanel.add(inputPanel, BorderLayout.NORTH);
        calculatorPanel.add(buttonPanel, BorderLayout.CENTER);
        calculatorPanel.add(resultPanel, BorderLayout.SOUTH);

        // Add the calculator panel to the frame
        frame.getContentPane().add(calculatorPanel);

        // Set the size of the frame
        frame.setSize(250, 150);

        // Center the frame on the screen
        frame.setLocationRelativeTo(null);

        // Make the frame visible
        frame.setVisible(true);
    }
}



