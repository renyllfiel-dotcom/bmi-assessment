import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class Main {

    public static void main(String[] args) {

        JFrame window = new JFrame("BMI Assessment System");
        window.setSize(650, 700);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(220, 235, 250));

        JLabel title = new JLabel("BMI ASSESSMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(25, 118, 210));
        title.setBorder(new EmptyBorder(25, 10, 25, 10));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(new CompoundBorder(
                new LineBorder(new Color(180, 180, 180), 2, true),
                new EmptyBorder(25, 25, 25, 25)));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Segoe UI", Font.BOLD, 16);
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 15);

        JLabel lblAge = new JLabel("Enter Age:");
        JLabel lblSex = new JLabel("Select Sex:");
        JLabel lblWeight = new JLabel("Enter Weight (kg):");
        JLabel lblHeight = new JLabel("Enter Height (m):");

        lblAge.setFont(labelFont);
        lblSex.setFont(labelFont);
        lblWeight.setFont(labelFont);
        lblHeight.setFont(labelFont);

        JTextField txtAge = new JTextField(15);
        JTextField txtWeight = new JTextField(15);
        JTextField txtHeight = new JTextField(15);

        txtAge.setFont(fieldFont);
        txtWeight.setFont(fieldFont);
        txtHeight.setFont(fieldFont);

        txtAge.setBorder(new LineBorder(new Color(100, 149, 237), 2, true));
        txtWeight.setBorder(new LineBorder(new Color(100, 149, 237), 2, true));
        txtHeight.setBorder(new LineBorder(new Color(100, 149, 237), 2, true));

        String[] gender = {"Female", "Male"};

        JComboBox<String> cmbGender = new JComboBox<>(gender);
        cmbGender.setFont(fieldFont);
        cmbGender.setBackground(Color.WHITE);

        JButton btnCompute = new JButton("CALCULATE BMI");

        btnCompute.setFont(new Font("Segoe UI", Font.BOLD, 17));
        btnCompute.setBackground(new Color(0, 123, 255));
        btnCompute.setForeground(Color.WHITE);
        btnCompute.setFocusPainted(false);
        btnCompute.setPreferredSize(new Dimension(220, 45));

        JPanel resultPanel = new JPanel();
        resultPanel.setLayout(new GridLayout(4, 1, 10, 10));
        resultPanel.setBackground(new Color(245, 250, 255));

        resultPanel.setBorder(new CompoundBorder(
                new TitledBorder(
                        new LineBorder(new Color(0, 102, 204), 2, true),
                        "RESULT",
                        TitledBorder.LEFT,
                        TitledBorder.TOP,
                        new Font("Segoe UI", Font.BOLD, 16),
                        new Color(0, 102, 204)),
                new EmptyBorder(20, 20, 20, 20)));

        JLabel lblBMI = new JLabel("BMI Result:");
        JLabel lblStatus = new JLabel("Health Status:");
        JLabel lblFat = new JLabel("Body Fat:");
        JLabel lblAdvice = new JLabel("Advice:");

        Font resultFont = new Font("Segoe UI", Font.BOLD, 18);

        lblBMI.setFont(resultFont);
        lblStatus.setFont(resultFont);
        lblFat.setFont(resultFont);
        lblAdvice.setFont(new Font("Segoe UI", Font.ITALIC, 16));

        resultPanel.add(lblBMI);
        resultPanel.add(lblStatus);
        resultPanel.add(lblFat);
        resultPanel.add(lblAdvice);


        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(lblAge, gbc);

        gbc.gridx = 1;
        formPanel.add(txtAge, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(lblSex, gbc);

        gbc.gridx = 1;
        formPanel.add(cmbGender, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(lblWeight, gbc);

        gbc.gridx = 1;
        formPanel.add(txtWeight, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(lblHeight, gbc);

        gbc.gridx = 1;
        formPanel.add(txtHeight, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        formPanel.add(btnCompute, gbc);

        JPanel centerPanel = new JPanel(new BorderLayout(20, 20));
        centerPanel.setBackground(new Color(220, 235, 250));
        centerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        centerPanel.add(formPanel, BorderLayout.CENTER);
        centerPanel.add(resultPanel, BorderLayout.SOUTH);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        window.add(mainPanel);

        btnCompute.addActionListener(e -> {

            try {

                int age = Integer.parseInt(txtAge.getText());
                double weight = Double.parseDouble(txtWeight.getText());
                double height = Double.parseDouble(txtHeight.getText());

                if (age <= 0 || weight <= 0 || height <= 0) {

                    JOptionPane.showMessageDialog(window,
                            "Please enter valid positive values.",
                            "Input Error",
                            JOptionPane.WARNING_MESSAGE);

                    return;
                }

                int sex = cmbGender.getSelectedItem().equals("Male") ? 1 : 0;

                double bmi = weight / (height * height);

                double bodyFat =
                        (1.20 * bmi) + (0.23 * age) - (10.8 * sex) - 5.4;

                lblBMI.setText(String.format("BMI Result: %.2f", bmi));

                lblFat.setText(String.format("Body Fat: %.1f%%", bodyFat));

                if (bmi < 18.5) {

                    lblStatus.setText("Health Status: Underweight");
                    lblStatus.setForeground(Color.BLUE);

                    lblAdvice.setText("Advice: Eat healthy meals regularly.");

                    JOptionPane.showMessageDialog(window,
                            "You are UNDERWEIGHT.\nEat nutritious foods.",
                            "Health Warning",
                            JOptionPane.WARNING_MESSAGE);

                } else if (bmi < 25) {

                    lblStatus.setText("Health Status: Normal");
                    lblStatus.setForeground(new Color(0, 153, 0));

                    lblAdvice.setText("Advice: Keep maintaining your healthy lifestyle.");

                    JOptionPane.showMessageDialog(window,
                            "Congratulations!\nYour BMI is NORMAL.",
                            "Healthy Status",
                            JOptionPane.INFORMATION_MESSAGE);

                } else if (bmi < 30) {

                    lblStatus.setText("Health Status: Overweight");
                    lblStatus.setForeground(Color.ORANGE);

                    lblAdvice.setText("Advice: Exercise regularly and reduce sugar.");

                    JOptionPane.showMessageDialog(window,
                            "You are OVERWEIGHT.\nExercise regularly.",
                            "Health Warning",
                            JOptionPane.WARNING_MESSAGE);

                } else {

                    lblStatus.setText("Health Status: Obese");
                    lblStatus.setForeground(Color.RED);

                    lblAdvice.setText("Advice: Consult a doctor and improve diet.");

                    JOptionPane.showMessageDialog(window,
                            "You are OBESE.\nSeek medical advice.",
                            "Critical Warning",
                            JOptionPane.ERROR_MESSAGE);
                }

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(window,
                        "Invalid input.\nPlease enter numbers only.",
                        "ERROR",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }
}