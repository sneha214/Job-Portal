package com.jobPortal.job_portal.Security;


import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;


import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.jobPortal.job_portal.Entity.PaidSubscription;


public class InvoiceGenerator {

    public static ByteArrayInputStream generateInvoice(PaidSubscription sub) {

        Document doc = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(doc, out);
            doc.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Paragraph title = new Paragraph("Subscription Invoice", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            doc.add(title);
            doc.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(80);
            table.setSpacingBefore(20);

            table.addCell("Subscription ID");
            table.addCell(sub.getId() != null ? sub.getId().toString() : "N/A");

            table.addCell("Recruiter ID");
            table.addCell(sub.getRecruiterId() != null ? sub.getRecruiterId().toString() : "N/A");

            table.addCell("Employee ID");
            table.addCell(sub.getEmployeeId() != null ? sub.getEmployeeId().toString() : "N/A");

            table.addCell("Plan ID");
            table.addCell(sub.getPlanId() != null ? sub.getPlanId().toString() : "N/A");

            table.addCell("Amount");
            table.addCell(sub.getAmount() != null ? sub.getAmount().toString() : "N/A");

            table.addCell("Currency");
            table.addCell(sub.getCurrency() != null ? sub.getCurrency().toString() : "N/A");

            table.addCell("Payment Status");
            table.addCell(sub.getPaymentStatus() != null ? sub.getPaymentStatus().toString() : "N/A");

            table.addCell("Start Date");
            table.addCell(sub.getStartDate() != null ?
                    sub.getStartDate().format(DateTimeFormatter.ISO_DATE) : "N/A");

            table.addCell("End Date");
            table.addCell(sub.getEndDate() != null ?
                    sub.getEndDate().format(DateTimeFormatter.ISO_DATE) : "N/A");

            doc.add(table);
            doc.close();

        } catch (Exception e) {
            System.err.println("Error generating invoice PDF: " + e.getMessage());
        }

        return new ByteArrayInputStream(out.toByteArray());
    }
}
