package src.view;

import src.controller.JobFairController;
import src.model.JobFairModel.Candidate;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginView extends JFrame {
    private JobFairController controller;

    public LoginView(JobFairController controller) {
        this.controller = controller;
        setTitle("Job Fair Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2));

        JLabel lblId = new JLabel("User ID:");
        JTextField txtId = new JTextField();
        JLabel lblPwd = new JLabel("Password:");
        JPasswordField txtPwd = new JPasswordField();
        JButton btnLogin = new JButton("Login");

        add(lblId);
        add(txtId);
        add(lblPwd);
        add(txtPwd);
        add(new JLabel());
        add(btnLogin);

        btnLogin.addActionListener((ActionEvent e) -> {
            String id = txtId.getText().trim();
            String pwd = new String(txtPwd.getPassword()).trim();

            if (id.equals("admin")) {
                if (controller.loginAdmin(id, pwd)) {
                    dispose();
                    new AdminView(controller);
                } else {
                    JOptionPane.showMessageDialog(this, "รหัสผ่านไม่ถูกต้อง");
                }
            } else {
                Candidate user = controller.loginCandidate(id, pwd);
                if (user == null) {
                    JOptionPane.showMessageDialog(this, "ไม่พบผู้ใช้งาน / รหัสผ่านไม่ถูกต้อง");
                } else {
                    dispose();
                    new CandidateView(controller, user);
                }
            }
        });

        setVisible(true);
    }
}

/*
 * ====================== Comment LoginView ======================
 * 1. LoginView เป็นหน้าจอ login GUI
 * 2. Components:
 * - txtId, txtPwd: รับ input จาก user
 * - btnLogin: กดเพื่อ login
 * 3. เชื่อม Controller:
 * - loginAdmin(id,pwd) สำหรับ admin
 * - loginCandidate(id,pwd) สำหรับ candidate
 * 4. เมื่อ login สำเร็จ:
 * - admin → AdminView
 * - candidate → CandidateView
 * 5. ส่งข้อมูล Candidate object ไปยัง CandidateView หลัง login
 */