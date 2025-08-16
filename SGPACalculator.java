import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SGPACalculator extends JFrame {
    private JTextField numSubjectsField;
    private JTextField[] creditFields;
    private JTextField[] gradeFields;
    private JButton calculateButton;
    private JLabel resultLabel;

    public SGPACalculator() {
        setLayout(new FlowLayout());

        JLabel numSubjectsLabel = new JLabel("Enter the number of subjects:");
        add(numSubjectsLabel);

        numSubjectsField = new JTextField(5);
        add(numSubjectsField);

        JButton enterButton = new JButton("Enter");
        enterButton.addActionListener(new EnterButtonListener());
        add(enterButton);

        calculateButton = new JButton("Calculate CGPA");
        calculateButton.addActionListener(new CalculateButtonListener());
        add(calculateButton);

        resultLabel = new JLabel("Result: ");
        add(resultLabel);

        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private class EnterButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            int numSubjects = Integer.parseInt(numSubjectsField.getText());
            creditFields = new JTextField[numSubjects];
            gradeFields = new JTextField[numSubjects];

            for (int i = 0; i < numSubjects; i++) {
                JLabel creditLabel = new JLabel("Credit hours for subject " + (i + 1) + ":");
                add(creditLabel);

                creditFields[i] = new JTextField(5);
                add(creditFields[i]);

                JLabel gradeLabel = new JLabel("Grade for subject " + (i + 1) + ":");
                add(gradeLabel);

                gradeFields[i] = new JTextField(5);
                add(gradeFields[i]);
            }

            validate();
            repaint();
        }
    }

    private class CalculateButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            float totalCredits = 0;
            float weightedSum = 0;

            for (int i = 0; i < creditFields.length; i++) {
                float credit = Float.parseFloat(creditFields[i].getText());
                float grade = Float.parseFloat(gradeFields[i].getText());

                weightedSum += credit * grade;
                totalCredits += credit;
            }

            float cgpa = weightedSum / totalCredits;
            resultLabel.setText("Result: " + String.format("%.2f", cgpa));
        }
    }

    public static void main(String[] args) {
        new SGPACalculator();}
}