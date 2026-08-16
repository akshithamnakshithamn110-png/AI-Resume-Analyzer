package Resume.Analyzer.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class MissingSkillsService {

    public List<String> findMissingSkills(List<String> detectedSkills) {

        // Skills expected for a Java/Spring Boot fresher job
        List<String> requiredSkills = Arrays.asList(
                "Java",
                "SQL",
                "MySQL",
                "Spring Boot",
                "REST API",
                "Hibernate",
                "JPA",
                "Git",
                "GitHub",
                "HTML",
                "CSS",
                "JavaScript"
        );

        List<String> missingSkills = new ArrayList<>();

        for (String requiredSkill : requiredSkills) {

            boolean found = false;

            if (detectedSkills != null) {

                for (String detectedSkill : detectedSkills) {

                    if (detectedSkill.equalsIgnoreCase(requiredSkill)) {
                        found = true;
                        break;
                    }
                }
            }

            if (!found) {
                missingSkills.add(requiredSkill);
            }
        }

        return missingSkills;
    }
}