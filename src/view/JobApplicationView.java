package src.view;

import src.controller.JobFairController;
import src.model.JobFairModel.Candidate;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class JobApplicationView extends JFrame {
    public JobApplicationView(JobFairController controller, Candidate candidate, String jobId, CandidateView parent) {
        setTitle("สมัครงาน");
        setSize(350, 150);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 1));

        JButton btnConfirm = new JButton("ยืนยันการสมัคร");
        btnConfirm.addActionListener((ActionEvent e) -> {
            boolean ok = controller.applyJob(jobId, candidate);
            if (ok) {
                JOptionPane.showMessageDialog(this, "สมัครงานเรียบร้อย!");
                parent.refreshJobs();
            } else {
                JOptionPane.showMessageDialog(this, "สมัครงานไม่สำเร็จ (อาจเกินวันปิดรับสมัคร)");
            }
        });

        add(new JLabel("สมัครงานตำแหน่ง: " + jobId));
        add(btnConfirm);

        setVisible(true);
    }
}

/*
 * ====================== Comment JobApplicationView ======================
 * 1. JobApplicationView: หน้าจอยืนยันสมัครงาน
 * 2. Components:
 * - JLabel: แสดง jobId
 * - JButton: กดยืนยันสมัครงาน
 * 3. เชื่อม Controller:
 * - applyJob(jobId,candidate): เพิ่ม Application
 * 4. หลังสมัครสำเร็จ → refresh ตาราง CandidateView
 */
