package com.test.test.service;

import com.test.test.domain.Report;
import com.test.test.mapper.ReportMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    private final ReportMapper reportMapper;

    public ReportService(ReportMapper reportMapper) {
        this.reportMapper = reportMapper;
    }

    public List<Report> getReportsByCustomerId(int customerId) {
        return reportMapper.findByCustomerId(customerId);
    }
}
