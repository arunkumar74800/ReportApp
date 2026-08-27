package com.example.Reports.utils;

import java.io.File;
import java.io.FileOutputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.Reports.entity.CitizenPlan;
import com.example.Reports.repo.CitizenPlanRepository;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import jakarta.servlet.http.HttpServletResponse;

@Component
public class PdfGenerator {

    @Autowired
    private CitizenPlanRepository planRepo;

    public void generate(HttpServletResponse response,List<CitizenPlan> plans, File f) throws Exception{
    Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, response.getOutputStream());
        PdfWriter.getInstance(document, new FileOutputStream(f));
        document.open();
        
        Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
        font.setSize(18);
        
         
        Paragraph p = new Paragraph("Citizen Plan Info", font);
        p.setAlignment(Paragraph.ALIGN_CENTER);
        document.add(p);

        PdfPTable table = new PdfPTable(8);
        table.setSpacingBefore(10);

        float[] columnWidths = {2.5f,5f,5f,5f,4f,4.5f,4.5f,4f};
        table.setWidths(columnWidths);
        table.setWidthPercentage(100);
        
        table.addCell("ID");
        table.addCell("Name");
        table.addCell("Plan Name");
        table.addCell("Plan Status");
        table.addCell("Gender");
        table.addCell("Start Date");
        table.addCell("End Date");
        table.addCell("Benefit Amt");


        for(CitizenPlan plan : plans){
        table.addCell(String.valueOf(plan.getCitizenId()));
        table.addCell(plan.getCitizenName());
        table.addCell(plan.getPlanName());
        table.addCell(plan.getPlanStatus());
        table.addCell(plan.getGender());
        table.addCell(plan.getPlanStartDate()+"");
        table.addCell(plan.getPlanEndDate()+"");
        table.addCell(plan.getBenefitAmt()+"");
        }

        document.add(table);
        document.close();

    }
}
