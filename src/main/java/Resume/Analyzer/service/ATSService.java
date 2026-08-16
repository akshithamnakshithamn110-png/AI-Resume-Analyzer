package Resume.Analyzer.service;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ATSService {

    public int calculateATSScore(
            String resumeText,
            List<String> detectedSkills) {

        int score = 0;

        // Resume content
        if (resumeText != null && !resumeText.isBlank()) {
            score += 20;
        }

        // Skills
        if (detectedSkills != null && !detectedSkills.isEmpty()) {
            score += Math.min(detectedSkills.size() * 2, 25);
        }

        // Resume sections
        if (resumeText != null) {

            String text = resumeText.toLowerCase();

            if (text.contains("education")) {
                score += 5;
            }

            if (text.contains("project")) {
                score += 5;
            }

            if (text.contains("skills")) {
                score += 5;
            }

            if (text.contains("objective")
                    || text.contains("summary")
                    || text.contains("profile")) {
                score += 5;
            }

            if (text.contains("experience")
                    || text.contains("internship")) {
                score += 5;
            }

            if (text.contains("certificate")
                    || text.contains("certification")) {
                score += 5;
            }
        }

        // Contact information
        if (resumeText != null) {

            String text = resumeText.toLowerCase();

            if (text.contains("@")) {
                score += 5;
            }

            if (text.matches("(?s).*\\d{10}.*")) {
                score += 5;
            }
        }

        return Math.min(score, 100);
    }
}