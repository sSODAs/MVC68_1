package src.view;

import src.controller.JobFairController;
import src.model.JobFairModel.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CandidateDetailView extends JFrame {

    public CandidateDetailView(JobFairController controller, Candidate candidate) {
        setTitle("รายละเอียดผู้สมัคร");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblName = new JLabel("ชื่อ: " + candidate.getFirstName() + " " + candidate.getLastName()
                + " | Email: " + candidate.getEmail());
        add(lblName, BorderLayout.NORTH);

        String[] cols = { "รหัสงาน", "ชื่อตำแหน่ง", "บริษัท", "วันที่สมัคร" };
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        for (Application a : controller.getApplicationsByCandidate(candidate.getId())) {
            Job j = controller.getJobById(a.getJobId());
            Company c = controller.getCompanyById(j.getCompanyId());
            model.addRow(new Object[] { j.getId(), j.getTitle(), c.getName(), a.getApplyDate() });
        }

        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);
        setVisible(true);
    }
}

/*
 * ====================== Comment CandidateDetailView ======================
 * 1. CandidateDetailView: แสดงรายละเอียด candidate และงานที่สมัคร
 * 2. Components:
 * - JLabel: ชื่อ + Email
 * - JTable: แสดง jobId, title, company name, applyDate
 * 3. เชื่อม Controller:
 * - getApplicationsByCandidate(candidateId): ดึง applications ของ candidate
 * - getJobById(jobId), getCompanyById(companyId): แปลง id → object
 */
