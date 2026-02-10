package com.test.test.web;

import com.test.test.service.CustomerService;
import com.test.test.service.ReportService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.security.Principal;

@Controller
public class PageController {

    private final CustomerService customerService;
    private final ReportService reportService;

    public PageController(CustomerService customerService, ReportService reportService) {
        this.customerService = customerService;
        this.reportService = reportService;
    }

    // 로그인 화면
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    // 고객사 목록 화면
    @GetMapping("/customers")
    public String customers(Model model, Principal principal) {
        model.addAttribute("title", "Customers");
        model.addAttribute("customers", customerService.getCustomers(principal.getName()));
        return "customers";
    }

    // 고객사별 보고서 목록 화면
    @GetMapping("/customers/{customerId}/reports")
    public String reports(@PathVariable int customerId, Model model) {
        model.addAttribute("title", "Reports");
        model.addAttribute("reports", reportService.getReportsByCustomerId(customerId));
        model.addAttribute("customerId", customerId);
        return "reports";
    }
}
