package net.javaguides.reportgen.batch;

import com.fasterxml.jackson.databind.ObjectMapper;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Component;

import java.io.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Component
public class ReportFileWriter {

    public static void writeToAllFormats(List<Account> accounts, String baseFileName) throws Exception {
        writeToExcel(accounts, baseFileName + ".xlsx");
        writeToPdfWithTemplate(accounts, baseFileName + ".pdf");
        writeToJson(accounts, baseFileName + ".json");
        writeToXml(accounts, baseFileName + ".xml");
        writeToText(accounts, baseFileName + ".txt");
        writeToCsv(accounts, baseFileName + ".csv");
    }

    private static void writeToExcel(List<Account> accounts, String fileName) throws Exception {
        InputStream templateStream = ReportFileWriter.class.getResourceAsStream("/templates/account_report_excel.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(templateStream);
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(accounts);
        Map<String, Object> parameters = new HashMap<>();
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
        JasperExportManager.exportReportToXmlFile(jasperPrint, fileName, false);
    }

    private static void writeToPdfWithTemplate(List<Account> accounts, String fileName) throws Exception {
        InputStream templateStream = ReportFileWriter.class.getResourceAsStream("/templates/account_report_pdf.jrxml");
        JasperReport jasperReport = JasperCompileManager.compileReport(templateStream);
        JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(accounts);
        Map<String, Object> parameters = new HashMap<>();
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
        JasperExportManager.exportReportToPdfFile(jasperPrint, fileName);
    }

    private static void writeToJson(List<Account> accounts, String fileName) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(new File(fileName), accounts);
    }

    private static void writeToXml(List<Account> accounts, String fileName) throws Exception {
        StringBuilder xmlBuilder = new StringBuilder("<Accounts>\n");
        for (Account account : accounts) {
            xmlBuilder.append("  <Account>\n")
                    .append("    <AccountId>").append(account.getAccountId()).append("</AccountId>\n")
                    .append("    <AccountName>").append(account.getAccountName()).append("</AccountName>\n")
                    .append("    <Age>").append(account.getAge()).append("</Age>\n")
                    .append("    <Balance>").append(account.getBalance()).append("</Balance>\n")
                    .append("  </Account>\n");
        }
        xmlBuilder.append("</Accounts>");

        try (BufferedWriter writer = new BufferedWriter(new java.io.FileWriter(fileName))) {
            writer.write(xmlBuilder.toString());
        }
    }

    private static void writeToText(List<Account> accounts, String fileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new java.io.FileWriter(fileName))) {
            writer.write("AccountId\tAccountName\tAge\tBalance\n");
            for (Account account : accounts) {
                writer.write(account.getAccountId() + "\t" + account.getAccountName() + "\t" + account.getAge() + "\t" + account.getBalance());
                writer.newLine();
            }
        }
    }

    private static void writeToCsv(List<Account> accounts, String fileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new java.io.FileWriter(fileName))) {
            writer.write("AccountId,AccountName,Age,Balance\n");
            for (Account account : accounts) {
                writer.write(account.getAccountId() + "," + account.getAccountName() + "," + account.getAge() + "," + account.getBalance());
                writer.newLine();
            }
        }
    }
}
