package com.studentmanagement;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Main extends JFrame {
    private static final Color NAVY = new Color(24, 38, 66);
    private static final Color BLUE = new Color(55, 110, 220);
    private static final Color BG = new Color(244, 247, 252);
    private static final Color TEXT = new Color(42, 52, 70);
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Student Name", "Department", "Email", "Phone"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(model);
    private final JLabel totalValue = new JLabel("0");
    private final JTextField searchField = new JTextField(20);
    private final JTextField idField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextField deptField = new JTextField();
    private final JTextField emailField = new JTextField();
    private final JTextField phoneField = new JTextField();

    public Main() {
        super("Student Management System");
        Database.initialize();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1000, 650));
        setSize(1180, 740);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        add(buildSidebar(), BorderLayout.WEST);
        add(buildMainPanel(), BorderLayout.CENTER);
        loadStudents();
    }

    private JPanel buildSidebar() {
        JPanel side = new JPanel();
        side.setBackground(NAVY);
        side.setPreferredSize(new Dimension(220, 0));
        side.setBorder(new EmptyBorder(28, 18, 24, 18));
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));

        JLabel brand = new JLabel("SMS  /  CAMPUS");
        brand.setForeground(Color.WHITE);
        brand.setFont(new Font("SansSerif", Font.BOLD, 19));
        JLabel sub = new JLabel("STUDENT PORTAL");
        sub.setForeground(new Color(160, 180, 215));
        sub.setFont(new Font("SansSerif", Font.PLAIN, 10));
        sub.setBorder(new EmptyBorder(7, 2, 35, 0));
        side.add(brand); side.add(sub);

        JLabel menu = new JLabel("MENU");
        menu.setForeground(new Color(135, 155, 190));
        menu.setFont(new Font("SansSerif", Font.BOLD, 11));
        menu.setBorder(new EmptyBorder(0, 3, 12, 0));
        side.add(menu);
        side.add(navLabel("▦   Dashboard", true));
        side.add(Box.createVerticalStrut(10));
        side.add(navLabel("▤   Student Records", false));
        side.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("<html><font color='#AAB9D3'>Java Swing Project<br>Version 1.0.0</font></html>");
        footer.setFont(new Font("SansSerif", Font.PLAIN, 11));
        side.add(footer);
        return side;
    }

    private JLabel navLabel(String text, boolean active) {
        JLabel label = new JLabel(text);
        label.setOpaque(true);
        label.setForeground(Color.WHITE);
        label.setBackground(active ? new Color(48, 67, 105) : NAVY);
        label.setFont(new Font("SansSerif", Font.BOLD, 13));
        label.setBorder(new EmptyBorder(13, 12, 13, 10));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JPanel buildMainPanel() {
        JPanel root = new JPanel(new BorderLayout(0, 20));
        root.setBackground(BG);
        root.setBorder(new EmptyBorder(28, 30, 28, 30));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        JLabel heading = new JLabel("Dashboard");
        heading.setFont(new Font("SansSerif", Font.BOLD, 27));
        heading.setForeground(NAVY);
        JLabel welcome = new JLabel("Manage student information in one place");
        welcome.setForeground(new Color(115, 126, 145));
        welcome.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        titles.add(heading); titles.add(Box.createVerticalStrut(5)); titles.add(welcome);
        top.add(titles, BorderLayout.WEST);
        root.add(top, BorderLayout.NORTH);

        JPanel content = new JPanel(new BorderLayout(0, 18));
        content.setOpaque(false);
        content.add(buildSummaryCard(), BorderLayout.NORTH);
        content.add(buildRecordsPanel(), BorderLayout.CENTER);
        root.add(content, BorderLayout.CENTER);
        return root;
    }

    private JPanel buildSummaryCard() {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 235, 244)),
                new EmptyBorder(18, 22, 18, 22)));
        JLabel label = new JLabel("TOTAL STUDENTS");
        label.setForeground(new Color(115, 126, 145));
        label.setFont(new Font("SansSerif", Font.BOLD, 11));
        totalValue.setFont(new Font("SansSerif", Font.BOLD, 31));
        totalValue.setForeground(NAVY);
        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.add(label); left.add(Box.createVerticalStrut(5)); left.add(totalValue);
        JLabel icon = new JLabel("👨‍🎓");
        icon.setFont(new Font("SansSerif", Font.PLAIN, 32));
        icon.setBorder(new EmptyBorder(0, 0, 0, 15));
        card.add(left, BorderLayout.WEST); card.add(icon, BorderLayout.EAST);
        card.setPreferredSize(new Dimension(0, 112));
        return card;
    }

    private JPanel buildRecordsPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 14));
        panel.setOpaque(false);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel title = new JLabel("Student Records");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(NAVY);
        header.add(title, BorderLayout.WEST);

        JPanel search = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        search.setOpaque(false);
        searchField.setToolTipText("Search by student ID or name");
        searchField.setPreferredSize(new Dimension(190, 34));
        JButton searchBtn = button("Search", BLUE);
        JButton resetBtn = button("Reset", new Color(105, 119, 143));
        searchBtn.addActionListener(e -> searchStudents());
        resetBtn.addActionListener(e -> { searchField.setText(""); loadStudents(); });
        search.add(searchField); search.add(searchBtn); search.add(resetBtn);
        header.add(search, BorderLayout.EAST);
        panel.add(header, BorderLayout.NORTH);

        table.setRowHeight(34);
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(235, 240, 249));
        table.getTableHeader().setForeground(NAVY);
        table.setSelectionBackground(new Color(220, 232, 255));
        table.setGridColor(new Color(235, 239, 245));
        table.setShowVerticalLines(false);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(230, 235, 244)));
        panel.add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout(12, 12));
        bottom.setOpaque(false);
        bottom.add(buildForm(), BorderLayout.CENTER);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        actions.setOpaque(false);
        JButton add = button("Add Student", BLUE);
        JButton update = button("Update", new Color(28, 145, 110));
        JButton delete = button("Delete", new Color(205, 70, 75));
        JButton clear = button("Clear", new Color(105, 119, 143));
        add.addActionListener(e -> addStudent());
        update.addActionListener(e -> updateStudent());
        delete.addActionListener(e -> deleteStudent());
        clear.addActionListener(e -> clearForm());
        actions.add(add); actions.add(update); actions.add(delete); actions.add(clear);
        bottom.add(actions, BorderLayout.SOUTH);
        panel.add(bottom, BorderLayout.SOUTH);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int r = table.convertRowIndexToModel(table.getSelectedRow());
                idField.setText(model.getValueAt(r, 0).toString());
                nameField.setText(model.getValueAt(r, 1).toString());
                deptField.setText(model.getValueAt(r, 2).toString());
                emailField.setText(model.getValueAt(r, 3).toString());
                phoneField.setText(model.getValueAt(r, 4).toString());
            }
        });
        return panel;
    }

    private JPanel buildForm() {
        JPanel form = new JPanel(new GridLayout(2, 5, 10, 5));
        form.setBackground(Color.WHITE);
        form.setBorder(new EmptyBorder(12, 12, 12, 12));
        addField(form, "Student ID", idField);
        addField(form, "Full Name", nameField);
        addField(form, "Department", deptField);
        addField(form, "Email", emailField);
        addField(form, "Phone", phoneField);
        return form;
    }

    private void addField(JPanel panel, String label, JTextField field) {
        JPanel cell = new JPanel(new BorderLayout(0, 4));
        cell.setOpaque(false);
        JLabel l = new JLabel(label);
        l.setFont(new Font("SansSerif", Font.BOLD, 11));
        l.setForeground(new Color(95, 108, 130));
        field.setFont(new Font("SansSerif", Font.PLAIN, 12));
        field.setPreferredSize(new Dimension(120, 29));
        cell.add(l, BorderLayout.NORTH); cell.add(field, BorderLayout.CENTER);
        panel.add(cell);
    }

    private JButton button(String text, Color color) {
        JButton b = new JButton(text);
        b.setFocusPainted(false);
        b.setForeground(Color.WHITE);
        b.setBackground(color);
        b.setFont(new Font("SansSerif", Font.BOLD, 11));
        b.setBorder(new EmptyBorder(9, 13, 9, 13));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private boolean validateForm() {
        if (idField.getText().trim().isEmpty() || nameField.getText().trim().isEmpty()
                || deptField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Student ID, Name and Department are required.",
                    "Validation", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void addStudent() {
        if (!validateForm()) return;
        String sql = "INSERT INTO students(id,name,department,email,phone) VALUES(?,?,?,?,?)";
        try (Connection c = Database.connect(); PreparedStatement p = c.prepareStatement(sql)) {
            fillStatement(p);
            p.executeUpdate();
            showMessage("Student added successfully.");
            clearForm(); loadStudents();
        } catch (SQLException ex) { showError(ex); }
    }

    private void updateStudent() {
        if (!validateForm()) return;
        String sql = "UPDATE students SET name=?,department=?,email=?,phone=? WHERE id=?";
        try (Connection c = Database.connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, nameField.getText().trim());
            p.setString(2, deptField.getText().trim());
            p.setString(3, emailField.getText().trim());
            p.setString(4, phoneField.getText().trim());
            p.setString(5, idField.getText().trim());
            if (p.executeUpdate() == 0) {
                JOptionPane.showMessageDialog(this, "No student found with this ID.");
            } else {
                showMessage("Student updated successfully."); clearForm(); loadStudents();
            }
        } catch (SQLException ex) { showError(ex); }
    }

    private void deleteStudent() {
        String id = idField.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Select a student or enter a Student ID.");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Delete student " + id + "?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (choice != JOptionPane.YES_OPTION) return;
        try (Connection c = Database.connect();
             PreparedStatement p = c.prepareStatement("DELETE FROM students WHERE id=?")) {
            p.setString(1, id);
            if (p.executeUpdate() == 0) JOptionPane.showMessageDialog(this, "Student not found.");
            else { showMessage("Student deleted."); clearForm(); loadStudents(); }
        } catch (SQLException ex) { showError(ex); }
    }

    private void searchStudents() {
        String q = searchField.getText().trim();
        model.setRowCount(0);
        String sql = "SELECT * FROM students WHERE id LIKE ? OR name LIKE ? ORDER BY name";
        try (Connection c = Database.connect(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, "%" + q + "%"); p.setString(2, "%" + q + "%");
            try (ResultSet rs = p.executeQuery()) { while (rs.next()) addRow(rs); }
        } catch (SQLException ex) { showError(ex); }
        updateTotal();
    }

    private void loadStudents() {
        model.setRowCount(0);
        try (Connection c = Database.connect();
             PreparedStatement p = c.prepareStatement("SELECT * FROM students ORDER BY name");
             ResultSet rs = p.executeQuery()) {
            while (rs.next()) addRow(rs);
        } catch (SQLException ex) { showError(ex); }
        updateTotal();
    }

    private void addRow(ResultSet rs) throws SQLException {
        model.addRow(new Object[]{rs.getString("id"), rs.getString("name"),
                rs.getString("department"), rs.getString("email"), rs.getString("phone")});
    }

    private void updateTotal() {
        try (Connection c = Database.connect();
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT COUNT(*) FROM students")) {
            if (rs.next()) totalValue.setText(String.valueOf(rs.getInt(1)));
        } catch (SQLException ex) { showError(ex); }
    }

    private void fillStatement(PreparedStatement p) throws SQLException {
        p.setString(1, idField.getText().trim());
        p.setString(2, nameField.getText().trim());
        p.setString(3, deptField.getText().trim());
        p.setString(4, emailField.getText().trim());
        p.setString(5, phoneField.getText().trim());
    }

    private void clearForm() {
        idField.setText(""); nameField.setText(""); deptField.setText("");
        emailField.setText(""); phoneField.setText(""); table.clearSelection();
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
            catch (Exception ignored) {}
            new Main().setVisible(true);
        });
    }
}
