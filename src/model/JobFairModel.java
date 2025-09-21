package src.model;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.*;

// ================== Model ==================
public class JobFairModel {

    // ----------------- Entity -----------------
    public static class Company {
        private String id, name, email, location;

        public Company(String id, String name, String email, String location) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.location = location;
        }

        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }

        public String getLocation() {
            return location;
        }

        public String toString() {
            return id + "," + name + "," + email + "," + location;
        }
    }

    public static class Job {
        private String id, title, desc, companyId, deadline, status;

        public Job(String id, String title, String desc, String companyId, String deadline, String status) {
            this.id = id;
            this.title = title;
            this.desc = desc;
            this.companyId = companyId;
            this.deadline = deadline;
            this.status = status;
        }

        public String getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public String getDesc() {
            return desc;
        }

        public String getCompanyId() {
            return companyId;
        }

        public String getDeadline() {
            return deadline;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String s) {
            status = s;
        }

        public String toString() {
            return id + "," + title + "," + desc + "," + companyId + "," + deadline + "," + status;
        }
    }

    public static class Candidate {
        private String id, firstName, lastName, email, password;

        public Candidate(String id, String firstName, String lastName, String email, String password) {
            this.id = id;
            this.firstName = firstName;
            this.lastName = lastName;
            this.email = email;
            this.password = password;
        }

        public String getId() {
            return id;
        }

        public String getFirstName() {
            return firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public String getEmail() {
            return email;
        }

        public String getPassword() {
            return password;
        }

        public String toString() {
            return id + "," + firstName + "," + lastName + "," + email + "," + password;
        }
    }

    public static class Application {
        private String jobId, candidateId, applyDate;

        public Application(String jobId, String candidateId, String applyDate) {
            this.jobId = jobId;
            this.candidateId = candidateId;
            this.applyDate = applyDate;
        }

        public String getJobId() {
            return jobId;
        }

        public String getCandidateId() {
            return candidateId;
        }

        public String getApplyDate() {
            return applyDate;
        }

        public String toString() {
            return jobId + "," + candidateId + "," + applyDate;
        }
    }

    // ----------------- Database Manager -----------------
    public static class DatabaseManager {

        // ใช้ relative path เพื่อให้ run ได้ทุกเครื่อง
        private static final String PATH = "./database/";

        // --- Companies ---
        public static void saveCompanies(List<Company> list) {
            try (BufferedWriter w = new BufferedWriter(new OutputStreamWriter(
                    new FileOutputStream(PATH + "companies.txt"), Charset.forName("UTF-8")))) {
                for (Company c : list)
                    w.write(c.toString() + "\n");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        public static List<Company> loadCompanies() {
            List<Company> list = new ArrayList<>();
            try {
                List<String> lines = Files.readAllLines(Paths.get(PATH + "companies.txt"), Charset.forName("UTF-8"));
                for (String line : lines) {
                    String[] p = line.split(",");
                    if (p.length >= 4)
                        list.add(new Company(p[0], p[1], p[2], p[3]));
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            return list;
        }

        // --- Jobs ---
        public static void saveJobs(List<Job> list) {
            try (BufferedWriter w = new BufferedWriter(new OutputStreamWriter(
                    new FileOutputStream(PATH + "jobs.txt"), Charset.forName("UTF-8")))) {
                for (Job j : list)
                    w.write(j.toString() + "\n");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        public static List<Job> loadJobs() {
            List<Job> list = new ArrayList<>();
            try {
                List<String> lines = Files.readAllLines(Paths.get(PATH + "jobs.txt"), Charset.forName("UTF-8"));
                for (String line : lines) {
                    String[] p = line.split(",");
                    if (p.length >= 6)
                        list.add(new Job(p[0], p[1], p[2], p[3], p[4], p[5]));
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            return list;
        }

        // --- Candidates ---
        public static void saveCandidates(List<Candidate> list) {
            try (BufferedWriter w = new BufferedWriter(new OutputStreamWriter(
                    new FileOutputStream(PATH + "candidates.txt"), Charset.forName("UTF-8")))) {
                for (Candidate c : list)
                    w.write(c.toString() + "\n");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        public static List<Candidate> loadCandidates() {
            List<Candidate> list = new ArrayList<>();
            try {
                List<String> lines = Files.readAllLines(Paths.get(PATH + "candidates.txt"), Charset.forName("UTF-8"));
                for (String line : lines) {
                    String[] p = line.split(",");
                    if (p.length >= 5)
                        list.add(new Candidate(p[0], p[1], p[2], p[3], p[4]));
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            return list;
        }

        // --- Applications ---
        public static void saveApplications(List<Application> list) {
            try (BufferedWriter w = new BufferedWriter(new OutputStreamWriter(
                    new FileOutputStream(PATH + "applications.txt"), Charset.forName("UTF-8")))) {
                for (Application a : list)
                    w.write(a.toString() + "\n");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        public static List<Application> loadApplications() {
            List<Application> list = new ArrayList<>();
            try {
                List<String> lines = Files.readAllLines(Paths.get(PATH + "applications.txt"), Charset.forName("UTF-8"));
                for (String line : lines) {
                    String[] p = line.split(",");
                    if (p.length >= 3)
                        list.add(new Application(p[0], p[1], p[2]));
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            return list;
        }

    }
}

/*
 * ====================== Comment JobFairModel ======================
 * 1. JobFairModel: ประกอบด้วย entity 4 class (Company, Job, Candidate,
 * Application) เป็น model ของระบบ
 * 2. DatabaseManager: อ่าน/เขียนไฟล์ text (companies.txt, jobs.txt,
 * candidates.txt, applications.txt)
 * - saveXXX(list): บันทึก List ของ entity เป็นไฟล์
 * - loadXXX(): โหลดไฟล์เป็น List ของ entity
 * 3. ใช้ Charset UTF-8 + relative path "database/" เพื่อให้ run ได้ทุกเครื่อง
 * 4. Entity ส่งข้อมูลกันด้วย constructor และ getter
 */
