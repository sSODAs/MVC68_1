package src.controller;

import src.model.JobFairModel.*;
import java.time.LocalDate;
import java.util.*;

public class JobFairController {

    private List<Company> companies;
    private List<Job> jobs;
    private List<Candidate> candidates;
    private List<Application> applications;

    public JobFairController() {
        companies = DatabaseManager.loadCompanies();
        jobs = DatabaseManager.loadJobs();
        candidates = DatabaseManager.loadCandidates();
        applications = DatabaseManager.loadApplications();
    }

    // ---------------- Login ----------------
    public boolean loginAdmin(String id, String password) {
        return id.equals("admin") && password.equals("admin123");
    }

    public Candidate loginCandidate(String id, String password) {
        for(Candidate c:candidates){
            if(c.getId().equals(id) && c.getPassword().equals(password))
                return c;
        }
        return null;
    }

    // ---------------- Candidate ----------------
    public List<Job> getOpenJobs(){
        List<Job> open=new ArrayList<>();
        for(Job j:jobs)
            if(j.getStatus().trim().equalsIgnoreCase("เปิด"))
                open.add(j);
        return open;
    }

    public boolean applyJob(String jobId, Candidate candidate){
        Job job=getJobById(jobId);
        if(job==null) return false;

        LocalDate deadline=LocalDate.parse(job.getDeadline());
        LocalDate today=LocalDate.now();
        if(today.isAfter(deadline)) return false;

        Application app=new Application(jobId, candidate.getId(), today.toString());
        applications.add(app);
        DatabaseManager.saveApplications(applications);
        return true;
    }

    public List<Application> getApplicationsOfCandidate(Candidate candidate){
        List<Application> list=new ArrayList<>();
        for(Application a:applications)
            if(a.getCandidateId().equals(candidate.getId()))
                list.add(a);
        return list;
    }

    // ---------------- Admin ----------------
    public List<Candidate> getAllCandidates(){
        candidates.sort(Comparator.comparing(Candidate::getFirstName));
        return candidates;
    }

    public Candidate getCandidateById(String id){
        for(Candidate c:candidates)
            if(c.getId().equals(id))
                return c;
        return null;
    }

    public List<Application> getApplicationsByCandidate(String candidateId){
        List<Application> list=new ArrayList<>();
        for(Application a:applications)
            if(a.getCandidateId().equals(candidateId))
                list.add(a);
        return list;
    }

    public Company getCompanyById(String id){
        for(Company c:companies)
            if(c.getId().equals(id))
                return c;
        return null;
    }

    public Job getJobById(String id){
        for(Job j:jobs)
            if(j.getId().equals(id))
                return j;
        return null;
    }

    public int getApplicantCount(String jobId){
        int cnt=0;
        for(Application a:applications)
            if(a.getJobId().equals(jobId))
                cnt++;
        return cnt;
    }
}

/*
====================== Comment JobFairController ======================
1. Controller เป็นตัวกลางเชื่อม Model กับ View
2. โหลดข้อมูลจาก DatabaseManager เป็น List ของ Entity
3. จัดการ login, สมัครงาน, โหลด jobs เปิด, ดู applications ของ candidate
4. Admin: ดูรายชื่อ candidate, ดู applications, query company/job by id
5. Candidate: applyJob เช็ควัน deadline ก่อนเพิ่ม Application
6. ส่งข้อมูลกันเป็น Entity object List
*/
