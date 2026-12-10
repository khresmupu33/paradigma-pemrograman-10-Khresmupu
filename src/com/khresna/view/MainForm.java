package com.khresna.view;
// khresna 2572032
import com.khresna.dao.departementDaolmpl;
import com.khresna.dao.studentdaoimpl;
import com.khresna.entitas.departement;
import com.khresna.entitas.student;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.FlowLayout;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MainForm {
    private JSplitPane rootPanel;
    private JTextField textField1;
    private JTextField textField2;
    private JTextField textField4;
    private JTextArea textArea1;
    private JComboBox<departement> comboBox1;
    private JButton addDepartementButton;
    private JButton saveButton;
    private JButton resetButton;
    private JButton updateButton;
    private JTable tabelstudent;
    private JPanel panel1;

    private final departementDaolmpl departementDao = new departementDaolmpl();
    private final studentdaoimpl studentDao = new studentdaoimpl();
    private final List<student> students = new ArrayList<>();
    private final StudentTableModel studentTableModel = new StudentTableModel();
    private DefaultComboBoxModel<departement> departementModel = new DefaultComboBoxModel<>();

    public MainForm() {
        tabelstudent.setModel(studentTableModel);
        tabelstudent.setAutoCreateRowSorter(true);
        tabelstudent.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelstudent.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFormFromSelection();
            }
        });

        saveButton.addActionListener(e -> saveStudent());
        updateButton.addActionListener(e -> updateStudent());
        resetButton.addActionListener(e -> resetForm());
        addDepartementButton.addActionListener(e -> addDepartement());

        updateButton.setEnabled(false);
        loadDepartements();
        loadStudents();
    }

    private void loadDepartements() {
        try {
            List<departement> list = departementDao.fetchAll();
            departementModel = new DefaultComboBoxModel<>(list.toArray(new departement[0]));
            comboBox1.setModel(departementModel);
        } catch (SQLException | ClassNotFoundException ex) {
            showError("Gagal memuat department", ex);
        }
    }

    private void loadStudents() {
        try {
            students.clear();
            students.addAll(studentDao.fetchAll());
            studentTableModel.fireTableDataChanged();
        } catch (SQLException | ClassNotFoundException ex) {
            showError("Gagal memuat data mahasiswa", ex);
        }
    }

    private student readForm() {
        String id = textField1.getText().trim();
        String firstName = textField2.getText().trim();
        String lastName = textField4.getText().trim();
        String address = textArea1.getText().trim();
        departement dep = (departement) comboBox1.getSelectedItem();

        if (id.isEmpty() || firstName.isEmpty()) {
            throw new IllegalArgumentException("ID dan First Name wajib diisi.");
        }
        if (dep == null) {
            throw new IllegalArgumentException("Pilih department terlebih dahulu.");
        }

        student s = new student();
        s.setId(id);
        s.setFritsname(firstName);
        s.setLastname(lastName);
        s.setAddress(address);
        s.setDepartement(dep);
        return s;
    }

    private void saveStudent() {
        try {
            studentDao.insert(readForm());
            loadStudents();
            resetForm();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(panel1, ex.getMessage(), "Peringatan", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException | ClassNotFoundException ex) {
            showError("Gagal menyimpan data", ex);
        }
    }

    private void updateStudent() {
        try {
            studentDao.update(readForm());
            loadStudents();
            resetForm();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(panel1, ex.getMessage(), "Peringatan", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException | ClassNotFoundException ex) {
            showError("Gagal mengupdate data", ex);
        }
    }

    private void resetForm() {
        tabelstudent.clearSelection();
        textField1.setText("");
        textField2.setText("");
        textField4.setText("");
        textArea1.setText("");
        if (departementModel.getSize() > 0) {
            departementModel.setSelectedItem(departementModel.getElementAt(0));
        }
        textField1.setEditable(true);
        saveButton.setEnabled(true);
        updateButton.setEnabled(false);
    }

    private void fillFormFromSelection() {
        int viewRow = tabelstudent.getSelectedRow();
        if (viewRow < 0) {
            return;
        }
        student s = students.get(tabelstudent.convertRowIndexToModel(viewRow));
        textField1.setText(s.getId());
        textField2.setText(s.getFritsname());
        textField4.setText(s.getLastname() == null ? "" : s.getLastname());
        textArea1.setText(s.getAddress() == null ? "" : s.getAddress());
        selectDepartement(s.getDepartement().getId());
        textField1.setEditable(false);
        saveButton.setEnabled(false);
        updateButton.setEnabled(true);
    }

    private void selectDepartement(int id) {
        for (int i = 0; i < departementModel.getSize(); i++) {
            departement d = departementModel.getElementAt(i);
            if (d.getId() == id) {
                departementModel.setSelectedItem(d);
                return;
            }
        }
    }

    private void addDepartement() {
        String name = JOptionPane.showInputDialog(panel1, "Nama department baru:");
        if (name == null || name.isBlank()) {
            return;
        }
        try {
            departementDao.insert(name.trim());
            loadDepartements();
        } catch (SQLException | ClassNotFoundException ex) {
            showError("Gagal menambah department", ex);
        }
    }

    private void showError(String message, Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(panel1, message + ":\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void createUIComponents() {
        panel1 = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("MainForm");
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            frame.setContentPane(new MainForm().rootPanel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    private class StudentTableModel extends AbstractTableModel {
        private final String[] columns = {"ID", "FIRST NAME", "LAST NAME", "DEPARTMENT"};

        @Override
        public int getRowCount() {
            return students.size();
        }

        @Override
        public int getColumnCount() {
            return columns.length;
        }

        @Override
        public String getColumnName(int column) {
            return columns[column];
        }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            student s = students.get(rowIndex);
            switch (columnIndex) {
                case 0: return s.getId();
                case 1: return s.getFritsname();
                case 2: return s.getLastname();
                case 3: return s.getDepartement().getName();
                default: return "";
            }
        }
    }
}
