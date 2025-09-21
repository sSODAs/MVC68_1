package src.view;

import src.controller.JobFairController;
import src.model.JobFairModel.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class CandidateView extends JFrame {
    private JobFairController controller;
    private Candidate candidate;
    private JTable table;

    public CandidateView(JobFairController controller, Candidate candidate) {
        this.controller = controller;
        this.candidate = candidate;

        setTitle("Candidate - ตำแหน่งงานที่เปิด");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Header แสดงชื่อผู้สมัคร
        JLabel lblCandidateInfo = new JLabel(
                "ยินดีต้อนรับ: " + candidate.getFirstName() + " " + candidate.getLastName() +
                        " | Email: " + candidate.getEmail());
        lblCandidateInfo.setFont(new Font("Tahoma", Font.BOLD, 14));
        lblCandidateInfo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(lblCandidateInfo, BorderLayout.NORTH);

        // Table แสดง jobs ที่เปิด
        String[] cols = { "รหัสงาน", "ชื่อตำแหน่ง", "บริษัท", "วันสุดท้าย", "สถานะ" };
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        table = new JTable(model);

        loadOpenJobs(model);

        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        // Button สมัครงาน
        JButton btnApply = new JButton("สมัครงาน");
        btnApply.addActionListener((ActionEvent e) -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                String jobId = (String) table.getValueAt(row, 0);
                new JobApplicationView(controller, candidate, jobId, this);
            } else {
                JOptionPane.showMessageDialog(this, "กรุณาเลือกงานที่ต้องการสมัคร");
            }
        });
        add(btnApply, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void loadOpenJobs(DefaultTableModel model) {
        model.setRowCount(0);
        for (Job j : controller.getOpenJobs()) {
            Company c = controller.getCompanyById(j.getCompanyId());
            if (c != null) {
                model.addRow(new Object[] { j.getId(), j.getTitle(), c.getName(), j.getDeadline(), j.getStatus() });
            }
        }
    }

    public void refreshJobs() {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        loadOpenJobs(model);
    }
}

/*
 * ====================== Comment CandidateView ======================
 * 1. CandidateView: แสดงตำแหน่งงานที่เปิดสำหรับ candidate
 * 2. Components:
 * - JLabel: แสดงชื่อและ email candidate
 * - JTable: แสดง list ของ Job (id,title,company,deadline,status)
 * - JButton: สมัครงาน → เปิด JobApplicationView
 * 3. เชื่อม Controller:
 * - getOpenJobs(): ดึง jobs ที่เปิด
 * - getCompanyById(): ดึงชื่อบริษัท
 * 4. refreshJobs(): update ตารางหลังสมัครงาน
 */
