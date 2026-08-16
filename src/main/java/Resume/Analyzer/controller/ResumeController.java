package Resume.Analyzer.controller;

import Resume.Analyzer.service.ATSService;
import Resume.Analyzer.service.CareerRoadmapService;
import Resume.Analyzer.service.InterviewService;
import Resume.Analyzer.service.JobMatchingService;
import Resume.Analyzer.service.ResumeService;
import Resume.Analyzer.service.SkillService;
import Resume.Analyzer.service.SuggestionService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
public class ResumeController {

    private final ResumeService resumeService;
    private final SkillService skillService;
    private final JobMatchingService jobMatchingService;
    private final ATSService atsService;
    private final SuggestionService suggestionService;
    private final InterviewService interviewService;
    private final CareerRoadmapService careerRoadmapService;


    public ResumeController(
            ResumeService resumeService,
            SkillService skillService,
            JobMatchingService jobMatchingService,
            ATSService atsService,
            SuggestionService suggestionService,
            InterviewService interviewService,
            CareerRoadmapService careerRoadmapService) {

        this.resumeService = resumeService;
        this.skillService = skillService;
        this.jobMatchingService = jobMatchingService;
        this.atsService = atsService;
        this.suggestionService = suggestionService;
        this.interviewService = interviewService;
        this.careerRoadmapService = careerRoadmapService;
    }


    // ==========================================
    // RESUME PAGE
    // ==========================================

    @GetMapping("/resume")
    public String resumePage() {

        return "resume";
    }


    // ==========================================
    // ANALYZE RESUME
    // ==========================================

    @PostMapping("/upload-resume")
    public String analyzeResume(

            @RequestParam("file") MultipartFile file,

            @RequestParam("jobRole") String jobRole,

            @RequestParam("jobDescription") String jobDescription,

            Model model,

            HttpSession session) {

        try {

            // ==========================================
            // 1. EXTRACT RESUME TEXT
            // ==========================================

            String resumeText =
                    resumeService.extractText(file);


            // ==========================================
            // 2. DETECT RESUME SKILLS
            // ==========================================

            List<String> detectedSkills =
                    skillService.detectSkills(resumeText);


            // ==========================================
            // 3. DETECT JOB SKILLS
            // ==========================================

            List<String> requiredSkills =
                    skillService.detectJobSkills(jobDescription);


            // ==========================================
            // 4. MATCHING SKILLS
            // ==========================================

            List<String> matchingSkills =
                    jobMatchingService.findMatchingSkills(
                            detectedSkills,
                            requiredSkills
                    );


            // ==========================================
            // 5. MISSING SKILLS
            // ==========================================

            List<String> missingSkills =
                    jobMatchingService.findMissingSkills(
                            detectedSkills,
                            requiredSkills
                    );


            // ==========================================
            // 6. JOB MATCH SCORE
            // ==========================================

            int jobMatchScore =
                    jobMatchingService.calculateJobMatchScore(
                            detectedSkills,
                            requiredSkills
                    );


            // ==========================================
            // 7. ATS SCORE
            // ==========================================

            int atsScore =
                    atsService.calculateATSScore(
                            resumeText,
                            detectedSkills
                    );


            // ==========================================
            // 8. SUGGESTIONS
            // ==========================================

            List<String> suggestions =
                    suggestionService.generateSuggestions(
                            resumeText,
                            detectedSkills,
                            missingSkills
                    );


            // ==========================================
            // 9. INTERVIEW QUESTIONS
            // ==========================================

            List<String> interviewQuestions =
                    interviewService.generateQuestions(
                            resumeText,
                            jobRole,
                            jobDescription
                    );


            // ==========================================
            // 10. CAREER ROADMAP
            // ==========================================

            List<String> careerRoadmap =
                    careerRoadmapService.generateRoadmap(
                            jobRole
                    );


            // ==========================================
            // SAVE DATA FOR INTERVIEW PAGE
            // ==========================================

            session.setAttribute(
                    "resumeText",
                    resumeText
            );

            session.setAttribute(
                    "jobRole",
                    jobRole
            );

            session.setAttribute(
                    "jobDescription",
                    jobDescription
            );


            // ==========================================
            // SEND DATA TO ANALYSIS PAGE
            // ==========================================

            model.addAttribute(
                    "jobRole",
                    jobRole
            );

            model.addAttribute(
                    "jobDescription",
                    jobDescription
            );

            model.addAttribute(
                    "atsScore",
                    atsScore
            );

            model.addAttribute(
                    "jobMatchScore",
                    jobMatchScore
            );

            model.addAttribute(
                    "detectedSkills",
                    detectedSkills
            );

            model.addAttribute(
                    "requiredSkills",
                    requiredSkills
            );

            model.addAttribute(
                    "matchingSkills",
                    matchingSkills
            );

            model.addAttribute(
                    "missingSkills",
                    missingSkills
            );

            model.addAttribute(
                    "suggestions",
                    suggestions
            );

            model.addAttribute(
                    "interviewQuestions",
                    interviewQuestions
            );

            model.addAttribute(
                    "careerRoadmap",
                    careerRoadmap
            );


            // ==========================================
            // OPEN ANALYSIS PAGE
            // ==========================================

            return "analysis";

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            return "resume";
        }
    }
}