import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.border.TitledBorder;

public class task extends JFrame {

    private ArrayList<Student> students;
    private JTextField studentNameField;
    private JTextField gradesField;
    private JTextArea reportArea;

    public task() {
        students = new ArrayList<>();
        setTitle("Student Grade Tracker");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // Main panel with a border layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25)); // Increased overall padding
        mainPanel.setBackground(new Color(248, 250, 252)); // Even lighter, subtle background

        // Heading
        JLabel headingLabel = new JLabel("Student Grade Tracker", SwingConstants.CENTER);
        headingLabel.setFont(new Font("Segoe UI", Font.BOLD, 34)); // Slightly larger heading
        headingLabel.setForeground(new Color(30, 50, 80)); // Slightly darker professional blue
        headingLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0)); // More bottom padding
        mainPanel.add(headingLabel, BorderLayout.NORTH);

        // Content panel for form and display
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 35, 25)); // Increased gaps
        contentPanel.setBackground(new Color(248, 250, 252)); // Match main panel background
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE); // White background for form
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 230), 1), // Very light, subtle border
                BorderFactory.createEmptyBorder(25, 25, 25, 25))); // Increased inner padding
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12); // Increased insets
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Student Name
        gbc.gridx = 0;
        gbc.gridy = 0;
        JLabel studentNameLabel = new JLabel("Student Name:");
        studentNameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 17)); // Slightly larger font
        studentNameLabel.setForeground(new Color(60, 70, 80)); // Slightly darker text
        formPanel.add(studentNameLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        studentNameField = new JTextField(20);
        studentNameField.setFont(new Font("Segoe UI", Font.PLAIN, 17)); // Slightly larger font
        studentNameField.setBackground(new Color(238, 243, 247)); // Very light input field background
        studentNameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(205, 215, 225), 1), // Subtle border
                BorderFactory.createEmptyBorder(6, 12, 6, 12))); // Inner padding
        formPanel.add(studentNameField, gbc);

        // Grades (comma-separated)
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel gradesLabel = new JLabel("Grade (0-10):"); // Updated label
        gradesLabel.setFont(new Font("Segoe UI", Font.PLAIN, 17)); // Slightly larger font
        gradesLabel.setForeground(new Color(60, 70, 80)); // Slightly darker text
        formPanel.add(gradesLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gradesField = new JTextField(20);
        gradesField.setFont(new Font("Segoe UI", Font.PLAIN, 17)); // Slightly larger font
        gradesField.setBackground(new Color(238, 243, 247)); // Very light input field background
        gradesField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(205, 215, 225), 1), // Subtle border
                BorderFactory.createEmptyBorder(6, 12, 6, 12))); // Inner padding
        formPanel.add(gradesField, gbc);

        // Buttons
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 20)); // Increased gaps and vertical padding
        buttonPanel.setBackground(Color.WHITE); // Match form panel background
        JButton addStudentButton = new JButton("Add Student");
        addStudentButton.setFont(new Font("Segoe UI", Font.BOLD, 16)); // Slightly larger, bold font
        addStudentButton.setBackground(new Color(75, 145, 200)); // Refined blue
        addStudentButton.setForeground(Color.WHITE);
        addStudentButton.setFocusPainted(false);
        addStudentButton.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25)); // More padding
        JButton generateReportButton = new JButton("Generate Report");
        generateReportButton.setFont(new Font("Segoe UI", Font.BOLD, 16)); // Slightly larger, bold font
        generateReportButton.setBackground(new Color(80, 170, 100)); // Refined green
        generateReportButton.setForeground(Color.WHITE);
        generateReportButton.setFocusPainted(false);
        generateReportButton.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25)); // More padding
        buttonPanel.add(addStudentButton);
        buttonPanel.add(generateReportButton);
        formPanel.add(buttonPanel, gbc);

        contentPanel.add(formPanel);

        // Report panel (initially hidden)
        JPanel reportPanel = new JPanel(new BorderLayout());
        reportPanel.setBackground(Color.WHITE);
        reportPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 230), 1),
                BorderFactory.createEmptyBorder(25, 25, 25, 25))); // Increased inner padding
        reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Consolas", Font.PLAIN, 15)); // Slightly larger monospace font
        reportArea.setBackground(new Color(252, 253, 254)); // Very subtle off-white background
        reportArea.setForeground(new Color(40, 50, 60)); // Darker text
        JScrollPane scrollPane = new JScrollPane(reportArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(230, 235, 240))); // Subtle border for scroll pane

        reportPanel.add(scrollPane, BorderLayout.CENTER);
        // contentPanel.add(reportPanel); // Removed from initial display

        addStudentButton.addActionListener(e -> {
            String name = studentNameField.getText().trim();
            String gradesText = gradesField.getText().trim();

            if (name.isEmpty() || gradesText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both student name and grades.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            ArrayList<Double> grades = new ArrayList<>();
            try {
                double grade = Double.parseDouble(gradesText.trim());
                if (grade < 0 || grade > 10) {
                    JOptionPane.showMessageDialog(this, "Grade must be between 0 and 10.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                grades.add(grade);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid grade format. Please enter a number.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Check for duplicate student names
            for (Student s : students) {
                if (s.getName().equalsIgnoreCase(name)) {
                    JOptionPane.showMessageDialog(this, "Student with name '" + name + "' already exists.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            students.add(new Student(name, grades.get(0))); // Assuming only one grade
            studentNameField.setText("");
            gradesField.setText("");
            JOptionPane.showMessageDialog(this, "Student " + name + " added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
        });

        generateReportButton.addActionListener(e -> {
            if (students.isEmpty()) {
                reportArea.setText("No students added yet.");
            } else {
                StringBuilder report = new StringBuilder();
                report.append(String.format("%-20s %-15s %-10s %-10s %-10s\n", "Student Name", "Grade", "Average", "Highest", "Lowest")); // Changed Grades to Grade
                report.append("--------------------------------------------------------------------------------\n");

                double overallAverage = 0;
                double overallHighest = 0;
                double overallLowest = 11; // Grades are 0-10

                for (Student student : students) {
                    report.append(String.format("%-20s %-15.1f %-10.2f %-10.2f %-10.2f\n",
                            student.getName(),
                            student.getGrade(), // Changed getGrades to getGrade
                            student.getAverageGrade(),
                            student.getHighestGrade(),
                            student.getLowestGrade()));
                    overallAverage += student.getAverageGrade();
                    if (student.getHighestGrade() > overallHighest) {
                        overallHighest = student.getHighestGrade();
                    }
                    if (student.getLowestGrade() < overallLowest) {
                        overallLowest = student.getLowestGrade();
                    }
                }

                overallAverage /= students.size();

                report.append("--------------------------------------------------------------------------------\n");
                report.append(String.format("%-20s %-15s %-10.2f %-10.2f %-10.2f\n",
                        "Overall", "-", overallAverage, overallHighest, overallLowest));

                reportArea.setText(report.toString());
                reportArea.setCaretPosition(reportArea.getDocument().getLength()); // Scroll to the bottom
            }
            // Add report panel to contentPanel if not already added
            if (reportPanel.getParent() == null) {
                contentPanel.add(reportPanel);
                contentPanel.revalidate();
                contentPanel.repaint();
            }
        });

        add(mainPanel);
        setVisible(true);
    }

    private class Student {
        String name;
        Double grade;

        public Student(String name, Double grade) {
            this.name = name;
            this.grade = grade;
        }

        public String getName() {
            return name;
        }

        public Double getGrade() {
            return grade;
        }

        public double getAverageGrade() {
            return grade;
        }

        public double getHighestGrade() {
            return grade;
        }

        public double getLowestGrade() {
            return grade;
        }
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            // If Nimbus is not available, you can set the GUI to another look and feel.
        }
        SwingUtilities.invokeLater(() -> new task());
    }
}
