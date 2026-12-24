
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class GradeTracker extends JFrame {

    private ArrayList<Student> students = new ArrayList<>();

    private JTable table;
    private DefaultTableModel tableModel;

    private JLabel totalLabel;
    private JLabel averageLabel;
    private JLabel passLabel;
    private JLabel failLabel;

    private JTextField searchField;

    private final String[] subjects = {
        "Java",
        "Python",
        "Database",
        "Web Development",
        "Computer Networks"
    };

    private final Color NAVY = new Color(20, 35, 65);
    private final Color BLUE = new Color(48, 105, 190);
    private final Color BACKGROUND = new Color(242, 245, 250);
    private final Color WHITE = Color.WHITE;

    public GradeTracker() {

        setTitle("Student Grade Tracker");
        setSize(1150, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(BACKGROUND);

        setLayout(new BorderLayout(15, 15));

        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);

        refreshDashboard();
    }

    // Create application header
    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(NAVY);
        header.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel title = new JLabel("STUDENT GRADE TRACKER");

        title.setForeground(WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel subtitle = new JLabel(
            "Academic Performance Management System"
        );

        subtitle.setForeground(new Color(190, 205, 225));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setOpaque(false);

        textPanel.add(title);
        textPanel.add(subtitle);

        header.add(textPanel, BorderLayout.WEST);

        return header;
    }

    // Create dashboard content
    private JPanel createMainContent() {

        JPanel main = new JPanel(new BorderLayout(15, 20));

        main.setOpaque(false);
        main.setBorder(
            BorderFactory.createEmptyBorder(15, 20, 10, 20)
        );

        main.add(createStatistics(), BorderLayout.NORTH);
        main.add(createStudentSection(), BorderLayout.CENTER);

        return main;
    }

    // Dashboard statistics
    private JPanel createStatistics() {

        JPanel panel = new JPanel(new GridLayout(1, 4, 15, 0));

        panel.setOpaque(false);

        totalLabel = new JLabel("0");
        averageLabel = new JLabel("0.00");
        passLabel = new JLabel("0");
        failLabel = new JLabel("0");

        panel.add(createCard("TOTAL STUDENTS", totalLabel,
            new Color(48, 105, 190)));

        panel.add(createCard("CLASS AVERAGE", averageLabel,
            new Color(20, 145, 110)));

        panel.add(createCard("PASSED STUDENTS", passLabel,
            new Color(35, 150, 90)));

        panel.add(createCard("FAILED STUDENTS", failLabel,
            new Color(210, 75, 75)));

        return panel;
    }

    // Create one statistics card
    private JPanel createCard(
        String heading,
        JLabel value,
        Color color
    ) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));

        card.setBackground(WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 5, 0, 0, color),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel label = new JLabel(heading);

        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(Color.GRAY);

        value.setFont(new Font("Arial", Font.BOLD, 26));
        value.setForeground(color);

        card.add(label);
        card.add(value);

        return card;
    }

    // Student table and action buttons
    private JPanel createStudentSection() {

        JPanel panel = new JPanel(new BorderLayout(10, 15));

        panel.setBackground(WHITE);

        panel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JPanel top = new JPanel(new BorderLayout());

        top.setOpaque(false);

        JLabel heading = new JLabel("Student Records");

        heading.setFont(new Font("Arial", Font.BOLD, 20));

        searchField = new JTextField(15);

        JButton searchButton = createButton("Search", BLUE);

        searchButton.addActionListener(e -> searchStudent());

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        searchPanel.setOpaque(false);

        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        top.add(heading, BorderLayout.WEST);
        top.add(searchPanel, BorderLayout.EAST);

        panel.add(top, BorderLayout.NORTH);

        String[] columns = {
            "Student ID",
            "Student Name",
            "Total",
            "Average",
            "Highest",
            "Lowest",
            "Grade",
            "Result"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);

        table.setRowHeight(32);

        table.setFont(new Font("Arial", Font.PLAIN, 13));

        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(WHITE);

        JScrollPane scrollPane = new JScrollPane(table);

        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 10, 5)
        );

        buttons.setOpaque(false);

        JButton addButton = createButton("Add Student", BLUE);
        JButton updateButton = createButton("Update Marks",
            new Color(230, 150, 45));
        JButton deleteButton = createButton("Delete",
            new Color(200, 65, 65));
        JButton reportButton = createButton("View Report",
            new Color(20, 145, 110));
        JButton summaryButton = createButton("Class Summary",
            NAVY);

        addButton.addActionListener(e -> addStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        reportButton.addActionListener(e -> viewReport());
        summaryButton.addActionListener(e -> showClassSummary());

        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(reportButton);
        buttons.add(summaryButton);

        panel.add(buttons, BorderLayout.SOUTH);

        return panel;
    }

    // Create attractive buttons
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setBackground(color);
        button.setForeground(WHITE);

        button.setFocusPainted(false);

        button.setFont(new Font("Arial", Font.BOLD, 12));

        button.setBorder(
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    // Footer
    private JPanel createFooter() {

        JPanel footer = new JPanel();

        footer.setBackground(NAVY);

        JLabel text = new JLabel(
            "Student Grade Tracker | Developed with Java Swing"
        );

        text.setForeground(WHITE);

        text.setFont(new Font("Arial", Font.PLAIN, 12));

        footer.add(text);

        return footer;
    }

    // Add student
    private void addStudent() {

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();

        JTextField[] markFields = new JTextField[subjects.length];

        JPanel form = new JPanel(new GridLayout(7, 2, 10, 10));

        form.add(new JLabel("Student ID:"));
        form.add(idField);

        form.add(new JLabel("Student Name:"));
        form.add(nameField);

        for (int i = 0; i < subjects.length; i++) {

            markFields[i] = new JTextField();

            form.add(new JLabel(subjects[i] + ":"));
            form.add(markFields[i]);
        }

        int option = JOptionPane.showConfirmDialog(
            this,
            form,
            "Add New Student",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            int id = Integer.parseInt(idField.getText().trim());

            String name = nameField.getText().trim();

            if (id <= 0 || name.isEmpty()) {
                throw new IllegalArgumentException(
                    "Enter a valid ID and name."
                );
            }

            if (findStudent(id) != null) {
                throw new IllegalArgumentException(
                    "Student ID already exists."
                );
            }

            int[] marks = new int[subjects.length];

            for (int i = 0; i < subjects.length; i++) {

                marks[i] = Integer.parseInt(
                    markFields[i].getText().trim()
                );

                if (marks[i] < 0 || marks[i] > 100) {
                    throw new IllegalArgumentException(
                        "Marks must be between 0 and 100."
                    );
                }
            }

            Student student = new Student(id, name, marks);

            students.add(student);

            refreshDashboard();

            JOptionPane.showMessageDialog(
                this,
                "Student added successfully!"
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter valid numbers."
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                this,
                ex.getMessage()
            );
        }
    }

    // Find student
    private Student findStudent(int id) {

        for (Student student : students) {

            if (student.getStudentId() == id) {
                return student;
            }
        }

        return null;
    }

    // Find selected student
    private Student getSelectedStudent() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select a student from the table."
            );

            return null;
        }

        int id = (int) tableModel.getValueAt(row, 0);

        return findStudent(id);
    }

    // Update student marks
    private void updateStudent() {

        Student student = getSelectedStudent();

        if (student == null) {
            return;
        }

        int[] oldMarks = student.getMarks();

        JTextField[] fields = new JTextField[subjects.length];

        JPanel form = new JPanel(new GridLayout(5, 2, 10, 10));

        for (int i = 0; i < subjects.length; i++) {

            fields[i] = new JTextField(
                String.valueOf(oldMarks[i])
            );

            form.add(new JLabel(subjects[i] + ":"));
            form.add(fields[i]);
        }

        int option = JOptionPane.showConfirmDialog(
            this,
            form,
            "Update Marks - " + student.getStudentName(),
            JOptionPane.OK_CANCEL_OPTION
        );

        if (option != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            int[] newMarks = new int[subjects.length];

            for (int i = 0; i < subjects.length; i++) {

                newMarks[i] = Integer.parseInt(
                    fields[i].getText().trim()
                );

                if (newMarks[i] < 0 || newMarks[i] > 100) {
                    throw new IllegalArgumentException(
                        "Marks must be between 0 and 100."
                    );
                }
            }

            student.updateMarks(newMarks);

            refreshDashboard();

            JOptionPane.showMessageDialog(
                this,
                "Marks updated successfully!"
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Enter valid marks."
            );

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                this,
                ex.getMessage()
            );
        }
    }

    // Delete student
    private void deleteStudent() {

        Student student = getSelectedStudent();

        if (student == null) {
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Delete " + student.getStudentName() + "?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            students.remove(student);

            refreshDashboard();

            JOptionPane.showMessageDialog(
                this,
                "Student deleted successfully!"
            );
        }
    }

    // Search by ID or name
    private void searchStudent() {

        String query = searchField.getText().trim();

        if (query.isEmpty()) {
            refreshDashboard();
            return;
        }

        tableModel.setRowCount(0);

        for (Student student : students) {

            boolean matchesName = student.getStudentName()
                .toLowerCase()
                .contains(query.toLowerCase());

            boolean matchesId = String.valueOf(
                student.getStudentId()
            ).contains(query);

            if (matchesName || matchesId) {
                addStudentRow(student);
            }
        }
    }

    // Display student report
    private void viewReport() {

        Student student = getSelectedStudent();

        if (student == null) {
            return;
        }

        StringBuilder report = new StringBuilder();

        report.append("STUDENT REPORT CARD\n");
        report.append("==============================\n");

        report.append("ID: ")
            .append(student.getStudentId()).append("\n");

        report.append("Name: ")
            .append(student.getStudentName()).append("\n\n");

        int[] marks = student.getMarks();

        for (int i = 0; i < subjects.length; i++) {

            report.append(subjects[i])
                .append(": ")
                .append(marks[i])
                .append("\n");
        }

        report.append("\nTotal: ")
            .append(student.calculateTotal());

        report.append("\nAverage: ")
            .append(String.format("%.2f",
                student.calculateAverage()));

        report.append("\nHighest: ")
            .append(student.getHighestMark());

        report.append("\nLowest: ")
            .append(student.getLowestMark());

        report.append("\nGrade: ")
            .append(student.calculateGrade());

        report.append("\nResult: ")
            .append(student.getResult());

        JTextArea area = new JTextArea(report.toString());

        area.setEditable(false);

        area.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JOptionPane.showMessageDialog(
            this,
            new JScrollPane(area),
            "Student Report",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Class summary
    private void showClassSummary() {

        if (students.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "No student records available."
            );

            return;
        }

        double totalAverage = 0;

        int pass = 0;
        int fail = 0;

        Student top = students.get(0);

        Student lowest = students.get(0);

        for (Student student : students) {

            totalAverage += student.calculateAverage();

            if (student.calculateAverage() >
                top.calculateAverage()) {

                top = student;
            }

            if (student.calculateAverage() <
                lowest.calculateAverage()) {

                lowest = student;
            }

            if (student.getResult().equals("PASS")) {
                pass++;
            } else {
                fail++;
            }
        }

        double classAverage = totalAverage / students.size();

        String summary =
            "CLASS SUMMARY REPORT\n" +
            "==============================\n" +
            "Total Students: " + students.size() + "\n" +
            "Class Average: " +
                String.format("%.2f", classAverage) + "\n" +
            "Passed: " + pass + "\n" +
            "Failed: " + fail + "\n\n" +
            "Top Student: " + top.getStudentName() + "\n" +
            "Top Average: " +
                String.format("%.2f", top.calculateAverage()) + "\n\n" +
            "Lowest Student: " + lowest.getStudentName() + "\n" +
            "Lowest Average: " +
                String.format("%.2f", lowest.calculateAverage());

        JOptionPane.showMessageDialog(
            this,
            summary,
            "Class Summary",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    // Add student to table
    private void addStudentRow(Student student) {

        tableModel.addRow(new Object[] {

            student.getStudentId(),
            student.getStudentName(),
            student.calculateTotal(),
            String.format("%.2f", student.calculateAverage()),
            student.getHighestMark(),
            student.getLowestMark(),
            student.calculateGrade(),
            student.getResult()

        });
    }

    // Refresh table and dashboard statistics
    private void refreshDashboard() {

        tableModel.setRowCount(0);

        double totalAverage = 0;

        int pass = 0;
        int fail = 0;

        for (Student student : students) {

            addStudentRow(student);

            totalAverage += student.calculateAverage();

            if (student.getResult().equals("PASS")) {
                pass++;
            } else {
                fail++;
            }
        }

        totalLabel.setText(String.valueOf(students.size()));

        double average = students.isEmpty()
            ? 0
            : totalAverage / students.size();

        averageLabel.setText(String.format("%.2f", average));

        passLabel.setText(String.valueOf(pass));

        failLabel.setText(String.valueOf(fail));
    }
}
