package com.careerarchitect.backend.service;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.ByteArrayOutputStream;

@Service
public class PdfExportService {

    private final TemplateEngine templateEngine;

    public PdfExportService(TemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
    }

    public byte[] generatePdf() throws Exception {
        Context context = new Context();
        
        // 1. Basic Info
        context.setVariable("userName", "Rohan Pawar"); 
        context.setVariable("matchScore", 95);
        context.setVariable("topSkill", "Spring Boot & Java");
        context.setVariable("date", java.time.LocalDate.now().toString());

        // 2. Add Missing Skills (Growth Areas)
        java.util.List<String> missingSkills = java.util.Arrays.asList(
            "Docker & Containerization", 
            "AWS Cloud Practitioner", 
            "GraphQL APIs"
        );
        context.setVariable("missingSkills", missingSkills);

        // 3. Add Recommended Projects
        java.util.List<java.util.Map<String, String>> projects = java.util.Arrays.asList(
            java.util.Map.of(
                "title", "Microservices E-Commerce Gateway",
                "description", "Build a scalable API Gateway using Spring Cloud to route traffic between multiple backend services."
            ),
            java.util.Map.of(
                "title", "Real-Time Chat App",
                "description", "Implement WebSockets with Spring Boot and React to create a low-latency, real-time messaging application."
            ),
            java.util.Map.of(
                "title", "Automated CI/CD Pipeline",
                "description", "Set up GitHub Actions to automatically test, build, and deploy your Spring Boot Docker container."
            )
        );
        context.setVariable("projects", projects);

        // 4. Process and Generate
        String html = templateEngine.process("report", context);

        java.io.ByteArrayOutputStream outputStream = new java.io.ByteArrayOutputStream();
        com.openhtmltopdf.pdfboxout.PdfRendererBuilder builder = new com.openhtmltopdf.pdfboxout.PdfRendererBuilder();
        
        builder.useFastMode();
        builder.withHtmlContent(html, "");
        builder.toStream(outputStream);
        builder.run();

        return outputStream.toByteArray();
    }
}