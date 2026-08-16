package Resume.Analyzer.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SuggestionService {

    public List<String> generateSuggestions(
            String resumeText,
            List<String> detectedSkills,
            List<String> missingSkills) {

        List<String> suggestions = new ArrayList<>();

        String text = resumeText == null
                ? ""
                : resumeText.toLowerCase();

        // Skills
        if (detectedSkills == null || detectedSkills.isEmpty()) {

            suggestions.add(
                    "Add a clear Technical Skills section containing the technologies you know."
            );

        } else {

            suggestions.add(
                    "Keep your Technical Skills section clearly organized and relevant to the target role."
            );
        }

        // Missing skills
        if (missingSkills != null && !missingSkills.isEmpty()) {

            suggestions.add(
                    "Consider learning and adding relevant missing skills required by the selected job description."
            );

        } else {

            suggestions.add(
                    "Your resume contains the main detected skills required by the selected job description."
            );
        }

        // Projects
        if (!text.contains("project")) {

            suggestions.add(
                    "Add 2–3 relevant projects and clearly describe your contribution and technologies used."
            );

        } else {

            suggestions.add(
                    "Strengthen your project descriptions by explaining your role, technologies used and measurable results."
            );
        }

        // Experience / internship
        if (!text.contains("experience")
                && !text.contains("internship")) {

            suggestions.add(
                    "If applicable, include internships, training or practical experience related to your target role."
            );

        } else {

            suggestions.add(
                    "Describe your experience using action-oriented points and highlight measurable achievements."
            );
        }

        // Education
        if (!text.contains("education")) {

            suggestions.add(
                    "Add a clearly labelled Education section with your degree, college and relevant academic details."
            );
        }

        // Contact
        if (!text.contains("@")) {

            suggestions.add(
                    "Add a professional email address so recruiters can contact you easily."
            );
        }

        // Resume length/content
        if (text.length() < 500) {

            suggestions.add(
                    "Your resume appears to contain limited content. Add relevant projects, skills, education and experience."
            );

        } else {

            suggestions.add(
                    "Keep your resume concise, readable and focused on information relevant to your target role."
            );
        }

        return suggestions;
    }
}