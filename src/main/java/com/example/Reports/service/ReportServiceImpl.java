package com.example.Reports.service;

import java.io.File;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Reports.entity.CitizenPlan;
import com.example.Reports.repo.CitizenPlanRepository;
import com.example.Reports.request.SearchRequest;
import com.example.Reports.utils.ExcelGenerator;
import com.example.Reports.utils.MailUtils;
import com.example.Reports.utils.PdfGenerator;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private CitizenPlanRepository planRepo;

    @Autowired
    private ExcelGenerator excelGenerator;

    @Autowired
    private PdfGenerator pdfGenerator;

    @Autowired
    private MailUtils mailUtils;


    @Override
    public List<String> getPlanNames() {
       List<String> planNames = planRepo.getPlanNames();
       return planNames;
    }

    @Override
    public List<String> getPlanStatuses() {
        List<String> planStatuses = planRepo.getPlanStatuses();
        return planStatuses;
    }

    @Override
    public List<CitizenPlan> search(SearchRequest searchRequest) {

        return planRepo.search(
            searchRequest.getPlanName(),
            searchRequest.getPlanStatus(),
            searchRequest.getGender(),
            searchRequest.getStartDate(),
            searchRequest.getEndDate()
        );
    }


    @Override
    public boolean exportExcel(HttpServletResponse response) throws Exception{
    
         File f = new File("plans.xls");

        List<CitizenPlan> plans = planRepo.findAll();
        excelGenerator.generate(response, plans,f);

        String subject = "Text mail subject";
        String body = "<h1>Text mail body</h1>";
        String to ="arunkr15000@gmail.com";


        mailUtils.sendEmail(subject, body, to, f);
        f.delete();

        return true;

    }

    @Override
    public boolean exportPdf(HttpServletResponse response) throws Exception {
    
        File f = new File("plans.pdf");

        List<CitizenPlan> plans = planRepo.findAll();
        pdfGenerator.generate(response, plans,f);

        String subject = "Text mail subject";
        String body = "<h1>Text mail body</h1>";
        String to ="arunkr15000@gmail.com";


        mailUtils.sendEmail(subject, body, to, f);
        f.delete();
        
        return true;

    }

}
