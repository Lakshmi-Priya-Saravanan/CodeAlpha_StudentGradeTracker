package ui;

import model.Student;
import service.StudentManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Dashboard extends JFrame {

    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color SUCCESS_COLOR = new Color(39, 174, 96);
    private final Color DANGER_COLOR = new Color(231, 76, 60);
    private final Color WARNING_COLOR = new Color(243, 156, 18);
    private final Color BACKGROUND_COLOR = new Color(245, 247, 250);

    private StudentManager manager = new StudentManager();

    private JTextField nameField;
    private JTextField scoreField;

    private JButton addButton;
    private JButton searchButton;
    private JButton deleteButton;
    private JButton updateButton;
    private JButton exportButton;
    private JButton reportButton;

    private JTable table;
    private DefaultTableModel tableModel;

    private JLabel averageLabel;
    private JLabel highestLabel;
    private JLabel lowestLabel;
    private JLabel topperLabel;

    private int studentId = 1001;

    public Dashboard() {

        setTitle("Student Performance Analytics System");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        getContentPane().setBackground(BACKGROUND_COLOR);
        setLayout(new BorderLayout());

        createTopPanel();
        createTable();
        createAnalyticsPanel();
        loadSavedData();
        setupActions();

        setVisible(true);
    }

    private void createTopPanel() {

        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(PRIMARY_COLOR);

        JLabel title = new JLabel("Student Performance Analytics System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));

        headerPanel.add(title);

        JPanel inputPanel = new JPanel();

        inputPanel.add(new JLabel("Student Name"));

        nameField = new JTextField(15);
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Score"));

        scoreField = new JTextField(10);
        inputPanel.add(scoreField);

        addButton = createButton(
                "Add Student",
                SUCCESS_COLOR
        );

        searchButton = createButton(
                "Search",
                PRIMARY_COLOR
        );

        updateButton = createButton(
                "Update",
                WARNING_COLOR
        );

        deleteButton = createButton(
                "Delete",
                DANGER_COLOR
        );

        inputPanel.add(addButton);
        inputPanel.add(searchButton);
        inputPanel.add(updateButton);
        inputPanel.add(deleteButton);

        JPanel topPanel =
                new JPanel(new BorderLayout());

        topPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );

        topPanel.add(
                inputPanel,
                BorderLayout.SOUTH
        );

        add(topPanel, BorderLayout.NORTH);

        exportButton = createButton(
                "Export CSV",
                new Color(142,68,173)
        );

        inputPanel.add(exportButton);

        reportButton = createButton(
                "View Report",
                new Color(52,73,94)
        );

        inputPanel.add(reportButton);

        reportButton.addActionListener(
                e -> showFullReport()
        );
    }

    private JButton createButton(
            String text,
            Color color
    ) {

        JButton button =
                new JButton(text);

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);

        return button;
    }

    private void createTable() {

        String[] columns = {
                "ID",
                "Name",
                "Score",
                "Grade",
                "Status"
        };

        tableModel =
                new DefaultTableModel(
                        columns,
                        0
                );

        table =
                new JTable(tableModel);

        table.setRowHeight(40);

        table.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        15
                )
        );

        table.getTableHeader()
                .setBackground(PRIMARY_COLOR);

        table.getTableHeader()
                .setForeground(Color.WHITE);

        table.getTableHeader()
                .setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                16
                        )
                );

        table.getTableHeader()
                .setPreferredSize(
                        new Dimension(
                                100,
                                40
                        )
                );

        JScrollPane scrollPane =
                new JScrollPane(table);

        JPanel centerPanel =
                new JPanel(new BorderLayout());

        centerPanel.setBorder(
                BorderFactory
                        .createEmptyBorder(
                                10,
                                10,
                                10,
                                10
                        )
        );

        centerPanel.add(scrollPane);

        add(centerPanel, BorderLayout.CENTER);
    }
    private void createAnalyticsPanel() {

        JPanel analyticsPanel = new JPanel(
                new GridLayout(2, 2, 15, 15)
        );

        analyticsPanel.setBackground(BACKGROUND_COLOR);

        analyticsPanel.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(PRIMARY_COLOR, 2),
                        "SUMMARY REPORT",
                        0,
                        0,
                        new Font("Segoe UI", Font.BOLD, 18)
                )
        );

        averageLabel = new JLabel(
                "Average Score: 0",
                SwingConstants.CENTER
        );

        highestLabel = new JLabel(
                "Highest Score: 0",
                SwingConstants.CENTER
        );

        lowestLabel = new JLabel(
                "Lowest Score: 0",
                SwingConstants.CENTER
        );

        topperLabel = new JLabel(
                "Top Performer: N/A",
                SwingConstants.CENTER
        );

        Font reportFont =
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                );

        averageLabel.setFont(reportFont);
        highestLabel.setFont(reportFont);
        lowestLabel.setFont(reportFont);
        topperLabel.setFont(reportFont);

        averageLabel.setOpaque(true);
        highestLabel.setOpaque(true);
        lowestLabel.setOpaque(true);
        topperLabel.setOpaque(true);

        averageLabel.setBackground(Color.WHITE);
        highestLabel.setBackground(Color.WHITE);
        lowestLabel.setBackground(Color.WHITE);
        topperLabel.setBackground(Color.WHITE);

        averageLabel.setBorder(
                BorderFactory.createLineBorder(PRIMARY_COLOR, 2)
        );

        highestLabel.setBorder(
                BorderFactory.createLineBorder(SUCCESS_COLOR, 2)
        );

        lowestLabel.setBorder(
                BorderFactory.createLineBorder(WARNING_COLOR, 2)
        );

        topperLabel.setBorder(
                BorderFactory.createLineBorder(DANGER_COLOR, 2)
        );

        analyticsPanel.add(averageLabel);
        analyticsPanel.add(highestLabel);
        analyticsPanel.add(lowestLabel);
        analyticsPanel.add(topperLabel);

        add(
                analyticsPanel,
                BorderLayout.SOUTH
        );
    }

    private void setupActions() {

        addButton.addActionListener(
                e -> addStudent()
        );

        searchButton.addActionListener(
                e -> searchStudent()
        );

        deleteButton.addActionListener(
                e -> deleteStudent()
        );

        updateButton.addActionListener(
                e -> updateStudent()
        );

        exportButton.addActionListener(
                e -> exportCSV()
        );
    }

    private void addStudent() {

        try {

            String name =
                    nameField.getText()
                            .trim();

            if(name.isEmpty()) {

                JOptionPane
                        .showMessageDialog(
                                this,
                                "Enter Student Name"
                        );

                return;
            }

            double score =
                    Double.parseDouble(
                            scoreField.getText()
                    );

            if(score < 0 || score > 100) {

                JOptionPane
                        .showMessageDialog(
                                this,
                                "Score must be between 0 and 100"
                        );

                return;
            }

            Student student =
                    new Student(
                            studentId++,
                            name,
                            score
                    );

            manager.addStudent(student);

            tableModel.addRow(
                    new Object[]{
                            student.getId(),
                            student.getName(),
                            student.getScore(),
                            student.getGrade(),
                            student.getStatus()
                    }
            );

            updateAnalytics();

            nameField.setText("");
            scoreField.setText("");

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Score"
            );
        }
        util.DataManager.saveData(
                manager.getStudents()
        );
    }

    private void searchStudent() {

        String input =
                JOptionPane.showInputDialog(
                        this,
                        "Enter Student ID"
                );

        try {

            int id =
                    Integer.parseInt(input);

            for(Student s :
                    manager.getStudents()) {

                if(s.getId() == id) {

                    JOptionPane
                            .showMessageDialog(
                                    this,
                                    "Student Found\n\n"
                                            + "ID: " + s.getId()
                                            + "\nName: " + s.getName()
                                            + "\nScore: " + s.getScore()
                                            + "\nGrade: " + s.getGrade()
                                            + "\nStatus: " + s.getStatus()
                            );

                    return;
                }
            }

            JOptionPane
                    .showMessageDialog(
                            this,
                            "Student Not Found"
                    );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid ID"
            );
        }

    }

    private void deleteStudent() {

        int row =
                table.getSelectedRow();

        if(row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select a Student"
            );

            return;
        }

        manager.getStudents().remove(row);

        tableModel.removeRow(row);

        updateAnalytics();

        util.DataManager.saveData(
                manager.getStudents()
        );
    }

    private void updateStudent() {

        int row =
                table.getSelectedRow();

        if(row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select a Student"
            );

            return;
        }

        Student student =
                manager.getStudents()
                        .get(row);

        String newName =
                JOptionPane
                        .showInputDialog(
                                this,
                                "Enter New Name",
                                student.getName()
                        );

        String scoreInput =
                JOptionPane
                        .showInputDialog(
                                this,
                                "Enter New Score",
                                student.getScore()
                        );

        try {

            double newScore =
                    Double.parseDouble(
                            scoreInput
                    );

            student.setName(newName);
            student.setScore(newScore);

            tableModel.setValueAt(
                    student.getName(),
                    row,
                    1
            );

            tableModel.setValueAt(
                    student.getScore(),
                    row,
                    2
            );

            tableModel.setValueAt(
                    student.getGrade(),
                    row,
                    3
            );

            tableModel.setValueAt(
                    student.getStatus(),
                    row,
                    4
            );

            updateAnalytics();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Score"
            );
        }

        util.DataManager.saveData(
                manager.getStudents()
        );
    }

    private void updateAnalytics() {

        averageLabel.setText(
                "Average Score: "
                        + String.format(
                        "%.2f",
                        manager.getAverage()
                )
        );

        highestLabel.setText(
                "Highest Score: "
                        + manager.getHighest()
        );

        lowestLabel.setText(
                "Lowest Score: "
                        + manager.getLowest()
        );

        if(manager.getTopper() != null) {

            topperLabel.setText(
                    "Top Performer: "
                            + manager
                            .getTopper()
                            .getName()
            );

        } else {

            topperLabel.setText(
                    "Top Performer: N/A"
            );
        }
    }

    private void exportCSV() {

        try {

            java.io.PrintWriter writer =
                    new java.io.PrintWriter(
                            "Student_Report.csv"
                    );

            writer.println(
                    "ID,Name,Score,Grade,Status"
            );

            for(Student s :
                    manager.getStudents()) {

                writer.println(
                        s.getId() + ","
                                + s.getName() + ","
                                + s.getScore() + ","
                                + s.getGrade() + ","
                                + s.getStatus()
                );
            }

            writer.close();

            JOptionPane.showMessageDialog(
                    this,
                    "CSV Exported Successfully!"
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Export Failed"
            );
        }
    }

    private void loadSavedData() {

        manager.setStudents(
                util.DataManager.loadData()
        );

        for(Student student :
                manager.getStudents()) {

            tableModel.addRow(
                    new Object[]{
                            student.getId(),
                            student.getName(),
                            student.getScore(),
                            student.getGrade(),
                            student.getStatus()
                    }
            );

            studentId =
                    Math.max(
                            studentId,
                            student.getId()+1
                    );
        }

        updateAnalytics();
    }

    private void showFullReport() {

        int passCount = 0;
        int failCount = 0;

        for(Student s :
                manager.getStudents()) {

            if(
                    s.getStatus()
                            .equals("PASS")
            ) {
                passCount++;
            }
            else {
                failCount++;
            }
        }

        String report =
                """
                ========= SUMMARY REPORT =========
    
                Total Students : %d
    
                Average Score  : %.2f
    
                Highest Score  : %.2f
    
                Lowest Score   : %.2f
    
                Top Performer  : %s
    
                Pass Count     : %d
    
                Fail Count     : %d
    
                ================================
                """
                        .formatted(
                                manager.getStudents().size(),
                                manager.getAverage(),
                                manager.getHighest(),
                                manager.getLowest(),
                                manager.getTopper() == null
                                        ? "N/A"
                                        : manager.getTopper().getName(),
                                passCount,
                                failCount
                        );

        JTextArea textArea =
                new JTextArea(report);

        textArea.setEditable(false);

        textArea.setFont(
                new Font(
                        "Monospaced",
                        Font.BOLD,
                        15
                )
        );

        JOptionPane.showMessageDialog(
                this,
                new JScrollPane(textArea),
                "Full Report",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}