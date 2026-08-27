package com.example.Reports.service;

import java.util.List;

import com.example.Reports.entity.CitizenPlan;
import com.example.Reports.request.SearchRequest;

import jakarta.servlet.http.HttpServletResponse;

public interface ReportService {

    public List<String> getPlanNames();

    public List<String> getPlanStatuses();

    public List<CitizenPlan> search(SearchRequest searchRequest);

    public boolean exportExcel(HttpServletResponse response)throws Exception;

    public boolean exportPdf(HttpServletResponse response)throws Exception;

}

