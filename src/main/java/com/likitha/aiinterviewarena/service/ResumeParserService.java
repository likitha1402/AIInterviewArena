package com.likitha.aiinterviewarena.service;

import org.springframework.stereotype.Service;
import java.io.File;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import java.io.IOException;

@Service
public class ResumeParserService {

    public String readPdf(String filePath) throws IOException {

        File file = new File(filePath);

        PDDocument document = Loader.loadPDF(file);

        PDFTextStripper pdfTextStripper =
                new PDFTextStripper();

        String text =
                pdfTextStripper.getText(document);

        document.close();

        return text;
    }

    public String extractSkills(String resumeText) {


        StringBuilder skills = new StringBuilder();

        if(resumeText.contains("Java"))
            skills.append("Java,");

        if(resumeText.contains("Spring"))
            skills.append("Spring Boot,");

        if(resumeText.contains("MySQL"))
            skills.append("MySQL,");

        if(resumeText.contains("React"))
            skills.append("React,");

        return skills.toString();
    }

}
