package ui;

import controller.TransactionController;
import model.ReportSummary;

import javax.swing.*;
import java.awt.*;

public class ViewReports extends JFrame {

    private JComboBox<String> periodBox;
    private JPanel resultPanel;
    private JLabel messageLabel;
    private final TransactionController controller = new TransactionController();

    public ViewReports() {
        setTitle("Financial Reports");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(20, 20));
        main.setBackground(new Color(241, 244, 249));
        main.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JPanel top = new JPanel(new BorderLayout(10, 10));
        top.setOpaque(false);

        JLabel heading = new JLabel("Financial Reports");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 26));
        heading.setForeground(new Color(24, 49, 83));

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        controls.setOpaque(false);

        JLabel selectLabel = new JLabel("Select Period:");
        selectLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));

        periodBox = new JComboBox<>(new String[]{"Monthly", "Weekly", "Yearly"});
        periodBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        periodBox.setPreferredSize(new Dimension(150, 30));

        JButton generateBtn = new JButton("Generate Report");
        generateBtn.setBackground(new Color(36, 99, 166));
        generateBtn.setForeground(Color.WHITE);
        generateBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        generateBtn.setFocusPainted(false);
        generateBtn.addActionListener(e -> generateReport());

        controls.add(selectLabel);
        controls.add(periodBox);
        controls.add(generateBtn);

        top.add(heading, BorderLayout.NORTH);
        top.add(controls, BorderLayout.CENTER);

        resultPanel = new JPanel();
        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
        resultPanel.setBackground(Color.WHITE);
        resultPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 218, 230), 1),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        messageLabel = new JLabel("Select a period and click Generate Report.");
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        resultPanel.add(messageLabel);

        JButton backBtn = new JButton("Back to Dashboard");
        backBtn.setBackground(new Color(24, 49, 83));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        backBtn.setFocusPainted(false);
        backBtn.setPreferredSize(new Dimension(200, 40));
        backBtn.addActionListener(e -> dispose());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.setOpaque(false);
        bottom.add(backBtn);

        main.add(top, BorderLayout.NORTH);
        main.add(resultPanel, BorderLayout.CENTER);
        main.add(bottom, BorderLayout.SOUTH);

        add(main);
        setVisible(true);
    }

    private JLabel createResultLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 18));
        label.setForeground(new Color(24, 49, 83));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        return label;
    }

    private void generateReport() {
        String period = (String) periodBox.getSelectedItem();
        ReportSummary report;
        try {
            report = controller.generateReport(period);
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        resultPanel.removeAll();

        if (report.hasData()) {
            JLabel reportTitle = new JLabel(period + " Report Summary");
            reportTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
            reportTitle.setForeground(new Color(36, 99, 166));
            reportTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

            resultPanel.add(reportTitle);
            resultPanel.add(Box.createVerticalStrut(20));
            resultPanel.add(createResultLabel(
                String.format("Total Income: Rs. %,.2f", report.getTotalIncome())));
            resultPanel.add(createResultLabel(
                String.format("Total Expenses: Rs. %,.2f", report.getTotalExpense())));
            resultPanel.add(createResultLabel(
                String.format("Savings: Rs. %,.2f", report.getSavings())));
        } else {
            JLabel noData = new JLabel("No data available for this period.");
            noData.setFont(new Font("Segoe UI", Font.ITALIC, 16));
            noData.setForeground(Color.RED);
            noData.setAlignmentX(Component.CENTER_ALIGNMENT);
            resultPanel.add(noData);
        }

        resultPanel.revalidate();
        resultPanel.repaint();
    }
}