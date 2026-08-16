package Resume.Analyzer.controller;

import Resume.Analyzer.service.InterviewService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @GetMapping("/interview")
    public String interview(
            HttpSession session,
            Model model) {

        String resumeText =
                (String) session.getAttribute("resumeText");

        String jobRole =
                (String) session.getAttribute("jobRole");

        String jobDescription =
                (String) session.getAttribute("jobDescription");


        // If interview page is opened directly
        if (resumeText == null) {
            resumeText = "";
        }

        if (jobRole == null || jobRole.isBlank()) {
            jobRole = "Software Developer";
        }

        if (jobDescription == null) {
            jobDescription = "";
        }


        List<String> questions =
                interviewService.generateQuestions(
                        resumeText,
                        jobRole,
                        jobDescription
                );


        model.addAttribute(
                "jobRole",
                jobRole
        );

        model.addAttribute(
                "questions",
                questions
        );


        return "interview";
    }
}