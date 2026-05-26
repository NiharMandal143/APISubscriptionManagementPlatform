package com.example.PlanMeter.service;


import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import org.springframework.stereotype.Service;
import javax.sql.DataSource;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

@Service
public class ReportService {

    private final DataSource dataSource;

    public ReportService(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public byte[] generateBillingReport() throws Exception {
        // 1. Fetch the .jrxml template stream
        InputStream reportStream = getClass().getResourceAsStream("/usage_report.jrxml");
        if (reportStream == null) {
            throw new RuntimeException("Template file usage_report.jrxml not found in classpath!");
        }

        // 2. Load the raw XML into a mutable JasperDesign object
        JasperDesign jasperDesign = JRXmlLoader.load(reportStream);

        // 3. Define our Master Query
        String query =
                "SELECT " +
                        "    us.USER_ID AS \"User Key\", " +
                        "    p.NAME AS \"Subscribed Pack\", " +
                        "    p.PRICE AS \"Pack Price\", " +
                        "    p.PER_API_RATE AS \"Rate Per Call\", " +
                        "    COUNT(l.ID) AS \"Total Calls Made\", " +
                        "    (COUNT(l.ID) * p.PER_API_RATE) AS \"Calculated Usage Cost\" " +
                        "FROM USER_SUBSCRIPTIONS us " +
                        "JOIN SUBSCRIPTION_PACKS p ON us.PACK_ID = p.ID " +
                        "LEFT JOIN API_USAGE_LOGS l ON us.USER_ID = l.USER_ID AND l.PACK_ID = p.ID " +
                        "GROUP BY us.USER_ID, p.NAME, p.PRICE, p.PER_API_RATE";
        // 4. Inject the query into the design object safely
        JRDesignQuery customQuery = new JRDesignQuery();
        customQuery.setText(query);
        jasperDesign.setQuery(customQuery);

        // 5. NOW compile the modified design into a read-only JasperReport object
        JasperReport jasperReport = JasperCompileManager.compileReport(jasperDesign);

        // 6. Setup runtime parameters
        Map<String, Object> parameters = new HashMap<>();
        parameters.put("ReportTitle", "APIPass Enterprise Analytics & Ledger Statement");

        // 7. Fill and Export to PDF
        try (Connection connection = dataSource.getConnection()) {
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, connection);
            return JasperExportManager.exportReportToPdf(jasperPrint);
        }
    }
}