package Resume.Analyzer.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class CareerRoadmapService {

    public List<String> generateRoadmap(String jobRole) {

        List<String> roadmap = new ArrayList<>();

        if (jobRole == null || jobRole.isBlank()) {
            return defaultRoadmap();
        }

        String role = jobRole.toLowerCase().trim();

        // ==========================================
        // JAVA DEVELOPER
        // ==========================================

        if (role.contains("java")) {

            roadmap.add(
                    "Master Core Java, OOP, Collections, Exception Handling and Multithreading."
            );

            roadmap.add(
                    "Learn Spring Boot, REST APIs, JPA, Hibernate and database integration."
            );

            roadmap.add(
                    "Build Java projects using Spring Boot, MySQL and REST APIs."
            );

            roadmap.add(
                    "Practice Java DSA, SQL, Spring Boot and Java interview questions."
            );
        }

        // ==========================================
        // PYTHON DEVELOPER
        // ==========================================

        else if (role.contains("python")) {

            roadmap.add(
                    "Strengthen Python, OOP, data structures and problem-solving skills."
            );

            roadmap.add(
                    "Learn Flask or Django, REST APIs and database integration."
            );

            roadmap.add(
                    "Build practical Python projects and deploy at least one project."
            );

            roadmap.add(
                    "Practice Python coding, SQL and Python interview questions."
            );
        }

        // ==========================================
        // FULL STACK DEVELOPER
        // ==========================================

        else if (role.contains("full stack")) {

            roadmap.add(
                    "Master HTML, CSS, JavaScript and responsive web development."
            );

            roadmap.add(
                    "Learn frontend frameworks and backend development with REST APIs."
            );

            roadmap.add(
                    "Learn databases, authentication, Git and deployment."
            );

            roadmap.add(
                    "Build complete full-stack projects and prepare for technical interviews."
            );
        }

        // ==========================================
        // FRONTEND DEVELOPER
        // ==========================================

        else if (role.contains("frontend")) {

            roadmap.add(
                    "Master HTML, CSS, JavaScript and responsive web development."
            );

            roadmap.add(
                    "Learn modern frontend frameworks, APIs and component-based development."
            );

            roadmap.add(
                    "Build responsive dashboards and real-world web applications."
            );

            roadmap.add(
                    "Practice JavaScript, frontend concepts and UI development questions."
            );
        }

        // ==========================================
        // BACKEND DEVELOPER
        // ==========================================

        else if (role.contains("backend")) {

            roadmap.add(
                    "Strengthen programming, OOP, data structures and backend fundamentals."
            );

            roadmap.add(
                    "Learn REST APIs, databases, authentication and backend frameworks."
            );

            roadmap.add(
                    "Build scalable backend projects with database integration."
            );

            roadmap.add(
                    "Practice backend, SQL, API and system design interview questions."
            );
        }

        // ==========================================
        // DATA ANALYST
        // ==========================================

        else if (role.contains("data analyst")) {

            roadmap.add(
                    "Learn statistics, Excel and fundamental data analysis concepts."
            );

            roadmap.add(
                    "Master SQL, Python, Pandas and NumPy for data analysis."
            );

            roadmap.add(
                    "Learn data visualization and dashboard development."
            );

            roadmap.add(
                    "Build data analysis projects and practice SQL and analytics interviews."
            );
        }

        // ==========================================
        // SOFTWARE ENGINEER
        // ==========================================

        else if (role.contains("software engineer")) {

            roadmap.add(
                    "Strengthen programming, OOP, DSA and core computer science concepts."
            );

            roadmap.add(
                    "Learn databases, APIs, Git and a backend or full-stack technology."
            );

            roadmap.add(
                    "Build 2–3 strong software projects demonstrating practical skills."
            );

            roadmap.add(
                    "Practice coding, SQL, technical concepts and HR interview questions."
            );
        }

        // ==========================================
        // SOFTWARE DEVELOPER
        // ==========================================

        else if (role.contains("software developer")) {

            roadmap.add(
                    "Strengthen programming fundamentals, OOP and DSA."
            );

            roadmap.add(
                    "Learn databases, APIs, Git and a suitable development framework."
            );

            roadmap.add(
                    "Build practical software projects demonstrating your technical skills."
            );

            roadmap.add(
                    "Practice coding, SQL, technical and HR interview questions."
            );
        }

        // ==========================================
        // MACHINE LEARNING ENGINEER
        // ==========================================

        else if (role.contains("machine learning")) {

            roadmap.add(
                    "Strengthen Python, mathematics, statistics and data structures."
            );

            roadmap.add(
                    "Learn NumPy, Pandas, Scikit-learn and fundamental machine learning algorithms."
            );

            roadmap.add(
                    "Build machine learning projects using real-world datasets."
            );

            roadmap.add(
                    "Learn model evaluation, deployment and practice ML interview questions."
            );
        }

        // ==========================================
        // DEFAULT
        // ==========================================

        else {

            return defaultRoadmap();
        }

        return roadmap;
    }


    private List<String> defaultRoadmap() {

        return new ArrayList<>(Arrays.asList(

                "Strengthen programming fundamentals and problem-solving skills.",

                "Learn the technical skills required for your selected job role.",

                "Build practical projects using technologies mentioned in the job description.",

                "Practice technical and HR interview questions for your target role."

        ));
    }
}