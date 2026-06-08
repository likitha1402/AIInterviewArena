package com.likitha.aiinterviewarena.controller;

import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import com.likitha.aiinterviewarena.service.ResumeParserService;
import com.likitha.aiinterviewarena.entity.Resume;
import com.likitha.aiinterviewarena.repository.ResumeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.likitha.aiinterviewarena.service.QuestionGeneratorService;
import java.util.List;

@RestController
@RequestMapping("/resume")
public class ResumeController {

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private QuestionGeneratorService questionGeneratorService;

    @Autowired
    private ResumeParserService resumeParserService;

    @PostMapping("/upload")
    public  List<String> uploadResume(@RequestParam("file") MultipartFile file) throws IOException {

        String uploadDir = System.getProperty("user.dir") + "/uploads/";
        File directory = new File(uploadDir);

        if(!directory.exists()) {
            directory.mkdirs();
        }

        String filePath = uploadDir + file.getOriginalFilename();

        file.transferTo(new File(filePath));

        Resume resume = new Resume();

        resume.setFileName(file.getOriginalFilename());
        resume.setFilePath(filePath);
        String resumeText =
                resumeParserService.readPdf(filePath);

        String skills =
                resumeParserService.extractSkills(resumeText);

        resume.setSkills(skills);

        Resume savedResume =
                resumeRepository.save(resume);

        List<String> questions =
                questionGeneratorService.generateQuestions(
                        skills);

        questionGeneratorService
                .saveQuestions(
                        questions,
                        savedResume.getId());

        return questions;

        //return "Resume Uploaded Successfully";
    }

    @GetMapping("/questions/{resumeId}")
    public List<String> generateQuestions(
            @PathVariable Long resumeId) {

        Resume resume =
                resumeRepository.findById(resumeId).orElse(null);

        if(resume == null) {
            return List.of("Resume Not Found");
        }

        List<String> questions =
                questionGeneratorService.generateQuestions(
                        resume.getSkills());

        questionGeneratorService
                .saveQuestions(
                        questions,
                        resume.getId());
        return questions;
    }

    @GetMapping("/read/{id}")
    public String readResume(
            @PathVariable Long id) throws IOException {

        Resume resume =
                resumeRepository.findById(id).orElse(null);

        if(resume == null) {
            return "Resume Not Found";
        }

        return resumeParserService.readPdf(
                resume.getFilePath());
    }


}
