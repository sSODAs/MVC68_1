package src.view;

import src.controller.JobFairController;
import src.model.JobFairModel.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class AdminView extends JFrame {
    private JobFairController controller;
    private JTable table;

    public AdminView(JobFairController controller) {
        this.controller = controller;
        setTitle("Admin - รายชื่อผู้สมัคร");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        String[] cols = { "รหัสผู้สมัคร", "ชื่อ", "นามสกุล", "อีเมล" };
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        for (Candidate c : controller.getAllCandidates()) {
            model.addRow(new Object[] { c.getId(), c.getFirstName(), c.getLastName(), c.getEmail() });
        }

        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        JButton btnDetail = new JButton("ดูรายละเอียดผู้สมัคร");
        btnDetail.addActionListener((ActionEvent e) -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String candidateId = (String) table.getValueAt(row, 0);
                Candidate c = controller.getCandidateById(candidateId);
                if (c != null)
                    new CandidateDetailView(controller, c);
            }
        });
        add(btnDetail, BorderLayout.SOUTH);
        setVisible(true);
    }
}

/*
 * ====================== Comment AdminView ======================
 * 1. AdminView: แสดงรายชื่อผู้สมัครทั้งหมด
 * 2. Components:
 * - JTable: แสดง candidate id, firstName, lastName, email
 * - JButton: ดูรายละเอียด → เปิด CandidateDetailView
 * 3. เชื่อม Controller:
 * - getAllCandidates(): ดึง list candidate
 * - getCandidateById(): ดึง candidate object สำหรับ detail
 */
