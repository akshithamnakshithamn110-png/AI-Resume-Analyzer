package Resume.Analyzer.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class SkillService {

    // ==========================================
    // AVAILABLE TECHNICAL SKILLS
    // ==========================================

    private final List<String> skillList = Arrays.asList(

            "Java",
            "Python",
            "JavaScript",
            "HTML",
            "CSS",
            "SQL",
            "MySQL",
            "Git",
            "GitHub",
            "Flask",
            "NumPy",
            "Pandas",
            "NLTK",
            "BeautifulSoup",
            "Machine Learning",
            "Data Science",
            "NLP",
            "Spring Boot",
            "Spring",
            "REST API",
            "Docker",
            "Hibernate",
            "JPA",
            "C",
            "C++",
            "DSA",
            "React",
            "Angular",
            "Node.js",
            "MongoDB",
            "AWS",
            "Linux"
    );


    // ==========================================
    // DETECT SKILLS FROM RESUME
    // ==========================================

    public List<String> detectSkills(String resumeText) {

        List<String> detectedSkills = new ArrayList<>();

        if (resumeText == null || resumeText.isBlank()) {
            return detectedSkills;
        }

        String text = resumeText.toLowerCase();

        for (String skill : skillList) {

            if (text.contains(skill.toLowerCase())) {

                detectedSkills.add(skill);
            }
        }

        return detectedSkills;
    }


    // ==========================================
    // DETECT SKILLS FROM JOB DESCRIPTION
    // ==========================================

    public List<String> detectJobSkills(String jobDescription) {

        List<String> requiredSkills = new ArrayList<>();

        if (jobDescription == null || jobDescription.isBlank()) {
            return requiredSkills;
        }

        String text = jobDescription.toLowerCase();

        for (String skill : skillList) {

            if (text.contains(skill.toLowerCase())) {

                requiredSkills.add(skill);
            }
        }

        return requiredSkills;
    }
}