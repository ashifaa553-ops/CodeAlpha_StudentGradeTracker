import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentGradeTracker {

    static ArrayList<String[]> students = new ArrayList<>();
    static DefaultTableModel tableModel;
    static JLabel avgLabel, highLabel, lowLabel;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Student Grade Tracker - CodeAlpha");
        frame.setSize(650, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().setBackground(new Color(245, 245, 245));

        JLabel title = new JLabel("Student Grade Tracker", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(33, 97, 140));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));

        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(new Color(245, 245, 245));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Student"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);

        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField nameField = new JTextField(15);
        nameField.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel gradeLabel = new JLabel("Grade (0-100):");
        gradeLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        JTextField gradeField = new JTextField(10);
        gradeField.setFont(new Font("Arial", Font.PLAIN, 14));

        JButton addBtn = new JButton("Add Student");
        addBtn.setBackground(new Color(33, 97, 140));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFont(new Font("Arial", Font.BOLD, 13));
        addBtn.setFocusPainted(false);

        JButton clearBtn = new JButton("Clear All");
        clearBtn.setBackground(new Color(192, 57, 43));
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setFont(new Font("Arial", Font.BOLD, 13));
        clearBtn.setFocusPainted(false);

        gbc.gridx = 0; gbc.gridy = 0;
        inputPanel.add(nameLabel, gbc);
        gbc.gridx = 1;
        inputPanel.add(nameField, gbc);
        gbc.gridx = 2;
        inputPanel.add(gradeLabel, gbc);
        gbc.gridx = 3;
        inputPanel.add(gradeField, gbc);
        gbc.gridx = 4;
        inputPanel.add(addBtn, gbc);
        gbc.gridx = 5;
        inputPanel.add(clearBtn, gbc);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(inputPanel, BorderLayout.CENTER);
        frame.add(topPanel, BorderLayout.NORTH);

        String[] columns = {"Student Name", "Grade", "Remarks"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        JTable table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(33, 97, 140));
        table.getTableHeader().setForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel summaryPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        summaryPanel.setBackground(new Color(235, 245, 251));
        summaryPanel.setBorder(BorderFactory.createTitledBorder("Summary Report"));

        avgLabel = new JLabel("Average: -");
        avgLabel.setFont(new Font("Arial", Font.BOLD, 14));
        avgLabel.setForeground(new Color(33, 97, 140));

        highLabel = new JLabel("Highest: -");
        highLabel.setFont(new Font("Arial", Font.BOLD, 14));
        highLabel.setForeground(new Color(39, 174, 96));

        lowLabel = new JLabel("Lowest: -");
        lowLabel.setFont(new Font("Arial", Font.BOLD, 14));
        lowLabel.setForeground(new Color(192, 57, 43));

        summaryPanel.add(avgLabel);
        summaryPanel.add(highLabel);
        summaryPanel.add(lowLabel);
        frame.add(summaryPanel, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String gradeText = gradeField.getText().trim();

            if (name.isEmpty() || gradeText.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter both name and grade!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                double grade = Double.parseDouble(gradeText);
                if (grade < 0 || grade > 100) {
                    JOptionPane.showMessageDialog(frame, "Grade must be between 0 and 100!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String remark = grade >= 90 ? "Excellent" : grade >= 75 ? "Good" : grade >= 50 ? "Average" : "Fail";
                students.add(new String[]{name, String.format("%.2f", grade), remark});
                tableModel.addRow(new Object[]{name, String.format("%.2f", grade), remark});

                updateSummary();
                nameField.setText("");
                gradeField.setText("");
                nameField.requestFocus();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Enter a valid number for grade!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        clearBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(frame, "Clear all students?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                students.clear();
                tableModel.setRowCount(0);
                avgLabel.setText("Average: -");
                highLabel.setText("Highest: -");
                lowLabel.setText("Lowest: -");
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        nameField.requestFocusInWindow();
    }

    static void updateSummary() {
        if (students.isEmpty()) return;
        double sum = 0, high = -1, low = 101;
        String highName = "", lowName = "";
        for (String[] s : students) {
            double g = Double.parseDouble(s[1]);
            sum += g;
            if (g > high) { high = g; highName = s[0]; }
            if (g < low)  { low = g;  lowName = s[0]; }
        }
        double avg = sum / students.size();
        avgLabel.setText(String.format("Average: %.2f", avg));
        highLabel.setText(String.format("Highest: %.2f (%s)", high, highName));
        lowLabel.setText(String.format("Lowest: %.2f (%s)", low, lowName));
    }
}