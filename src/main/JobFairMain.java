package src.main;

import src.controller.JobFairController;
import src.view.LoginView;
import javax.swing.SwingUtilities;

public class JobFairMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JobFairController controller = new JobFairController();
            new LoginView(controller);
        });
    }
}

/*
 * ====================== Comment JobFairMain ======================
 * 1. Main class เริ่มโปรแกรม
 * 2. สร้าง Controller และเปิด LoginView
 * 3. ใช้ SwingUtilities.invokeLater เพื่อให้ GUI run บน Event Dispatch Thread
 */
