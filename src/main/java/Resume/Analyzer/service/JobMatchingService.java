package Resume.Analyzer.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class JobMatchingService {

    private final List<String> skills = Arrays.asList(
            "java",
            "python",
            "javascript",
            "html",
            "css",
            "sql",
            "mysql",
            "git",
            "github",
            "flask",
            "spring boot",
            "spring",
            "rest api",
            "hibernate",
            "jpa",
            "numpy",
            "pandas",
            "nltk",
            "beautifulsoup",
            "machine learning",
            "data science",
            "nlp",
            "docker",
            "c",
            "c++"
    );

    // ==========================================
    // FIND REQUIRED SKILLS FROM JOB DESCRIPTION
    // ==========================================

    public List<String> findRequiredSkills(String jobDescription) {

        List<String> requiredSkills = new ArrayList<>();

        if (jobDescription == null || jobDescription.isBlank()) {
            return requiredSkills;
        }

        String text = jobDescription.toLowerCase();

        for (String skill : skills) {

            if (text.contains(skill)) {

                String formattedSkill =
                        skill.substring(0, 1).toUpperCase()
                                + skill.substring(1);

                requiredSkills.add(formattedSkill);
            }
        }

        return requiredSkills;
    }


    // ==========================================
    // FIND MATCHING SKILLS
    // ==========================================

    public List<String> findMatchingSkills(
            List<String> resumeSkills,
            List<String> jobSkills) {

        List<String> matchingSkills = new ArrayList<>();

        if (resumeSkills == null || jobSkills == null) {
            return matchingSkills;
        }

        for (String jobSkill : jobSkills) {

            for (String resumeSkill : resumeSkills) {

                if (resumeSkill.equalsIgnoreCase(jobSkill)) {

                    matchingSkills.add(jobSkill);
                    break;
                }
            }
        }

        return matchingSkills;
    }


    // ==========================================
    // FIND MISSING SKILLS
    // ==========================================

    public List<String> findMissingSkills(
            List<String> resumeSkills,
            List<String> jobSkills) {

        List<String> missingSkills = new ArrayList<>();

        if (jobSkills == null) {
            return missingSkills;
        }

        for (String jobSkill : jobSkills) {

            boolean found = false;

            if (resumeSkills != null) {

                for (String resumeSkill : resumeSkills) {

                    if (resumeSkill.equalsIgnoreCase(jobSkill)) {

                        found = true;
                        break;
                    }
                }
            }

            if (!found) {
                missingSkills.add(jobSkill);
            }
        }

        return missingSkills;
    }


    // ==========================================
    // CALCULATE JOB MATCH SCORE
    // ==========================================

    public int calculateJobMatchScore(
            List<String> resumeSkills,
            List<String> jobSkills) {

        if (jobSkills == null || jobSkills.isEmpty()) {
            return 0;
        }

        if (resumeSkills == null || resumeSkills.isEmpty()) {
            return 0;
        }

        int matchingCount = 0;

        for (String jobSkill : jobSkills) {

            for (String resumeSkill : resumeSkills) {

                if (resumeSkill.equalsIgnoreCase(jobSkill)) {

                    matchingCount++;
                    break;
                }
            }
        }

        return (matchingCount * 100) / jobSkills.size();
    }
}