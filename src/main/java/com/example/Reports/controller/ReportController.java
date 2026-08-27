package com.example.Reports.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.Reports.entity.CitizenPlan;
import com.example.Reports.request.SearchRequest;
import com.example.Reports.service.ReportServiceImpl;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class ReportController {

    @Autowired
    private ReportServiceImpl service;

    @GetMapping("/excel")
    public void excelExport(HttpServletResponse response) throws Exception{
        response.setContentType("application/octet-stream");
        response.addHeader("Content-Disposition", "attachment;filename=plans.xls");
        service.exportExcel(response);
    }

    @GetMapping("/pdf")
    public void pdfExport(HttpServletResponse response) throws Exception{
        response.setContentType("application/pdf");
        response.addHeader("Content-Disposition", "attachment;filename=plans.pdf");
        service.exportPdf(response);
    }


    @PostMapping("/search")
    public String handleSearch(@ModelAttribute("search") SearchRequest request, Model model){
        System.out.println(request);
        List<CitizenPlan> plans = service.search(request);
        //@ModelAttribute("search",request) esko yese bhi likh sakte hai model.addAtribute("search",request);
        model.addAttribute("plans", plans);
        init(model);
        return "index";
    }

    /**
     * This method is used to load index page
     * @param model
     * @return String
     */
    @GetMapping("/")
    public String indexPage(Model model){
        init(model);
        return "index";
    }
    private void init(Model model){
        model.addAttribute("search",new SearchRequest());
        model.addAttribute("planNames", service.getPlanNames());
        model.addAttribute("planStatuses",service.getPlanStatuses());
    }

}
