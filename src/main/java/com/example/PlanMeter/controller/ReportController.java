package com.example.PlanMeter.controller;

import com.example.PlanMeter.service.ReportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/api/v1/reports/billing-pdf")
    public ResponseEntity<byte[]> downloadBillingReport() {
        try {
            byte[] pdfBytes = reportService.generateBillingReport();

            // Set standard browser content disposition download headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "apipass_usage_statement.pdf");

            return ResponseEntity.ok()
                    .headers(headers)
                    .body(pdfBytes);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError()
                    .body(("ERROR: " + e.getMessage()).getBytes());
        }
    }
}