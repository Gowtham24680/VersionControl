package com.example.neoteric;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

@RestController
public class StudentController {

    // ✅ JSON Version (Default)
    @GetMapping(value = "/students", produces = "application/json")
    public Map<String, Object> getStudentJson() {
        Map<String, Object> student = new HashMap<>();
        student.put("firstName", "Gowtham");
        student.put("lastName", "Reddy");
        student.put("email", "gowtham@gmail.com");
        student.put("aadhaarNumber", "1234-5678-9012");
        student.put("course", "Computer Science");
        return student;
    }
    @GetMapping("/students/error")
    public Map<String, Object> triggerError() {
        throw new IllegalArgumentException("Invalid student request — please check input!");
    }

    // ✅ PDF Version (Triggered when Accept=application/pdf)
    @GetMapping(value = "/students", produces = "application/pdf")
    public ResponseEntity<byte[]> getStudentPdf() throws DocumentException {
        Map<String, Object> student = getStudentJson(); // reuse same data

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document();
        PdfWriter.getInstance(document, out);
        document.open();

        document.add(new Paragraph("Student Details"));
        document.add(new Paragraph("---------------------------"));
        document.add(new Paragraph("First Name: " + student.get("firstName")));
        document.add(new Paragraph("Last Name: " + student.get("lastName")));
        document.add(new Paragraph("Email: " + student.get("email")));
        document.add(new Paragraph("Aadhaar: " + student.get("aadhaarNumber")));
        document.add(new Paragraph("Course: " + student.get("course")));

        document.close();

        byte[] pdfBytes = out.toByteArray();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=student.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }
}
