package Resume.Analyzer.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InterviewService {

    public List<String> generateQuestions(
            String resumeText,
            String jobRole,
            String jobDescription) {

        List<String> questions = new ArrayList<>();

        String role = jobRole == null
                ? ""
                : jobRole.toLowerCase();

        String resume = resumeText == null
                ? ""
                : resumeText.toLowerCase();

        String job = jobDescription == null
                ? ""
                : jobDescription.toLowerCase();


        // ==========================================
        // JAVA DEVELOPER
        // ==========================================

        if (role.contains("java")) {

            questions.add("What are the main features of Java?");
            questions.add("Explain the four principles of Object-Oriented Programming.");
            questions.add("What is the difference between JDK, JRE and JVM?");
            questions.add("What is the difference between method overloading and method overriding?");
            questions.add("What is the difference between ArrayList and LinkedList?");
            questions.add("How does exception handling work in Java?");
            questions.add("What is multithreading in Java?");
            questions.add("What is the difference between an interface and an abstract class?");
            questions.add("What is Spring Boot and why is it used?");
            questions.add("What is dependency injection in Spring Boot?");
        }


        // ==========================================
        // PYTHON DEVELOPER
        // ==========================================

        else if (role.contains("python")) {

            questions.add("What are the main features of Python?");
            questions.add("What is the difference between a list, tuple and set in Python?");
            questions.add("What is the difference between == and is in Python?");
            questions.add("What are functions and lambda functions in Python?");
            questions.add("What is exception handling in Python?");
            questions.add("What is object-oriented programming in Python?");
            questions.add("What is Flask or Django and when would you use it?");
            questions.add("How do you connect a Python application to a database?");
            questions.add("What is Pandas and why is it useful?");
            questions.add("How would you optimize a Python program that is running slowly?");
        }


        // ==========================================
        // MACHINE LEARNING ENGINEER
        // ==========================================

        else if (role.contains("machine learning")) {

            questions.add("What is Machine Learning and how is it different from traditional programming?");
            questions.add("What is the difference between supervised and unsupervised learning?");
            questions.add("Explain the difference between classification and regression.");
            questions.add("What is overfitting and how can it be prevented?");
            questions.add("What is underfitting and how can it be identified?");
            questions.add("What is feature engineering and why is it important?");
            questions.add("What is data preprocessing and what steps are commonly performed?");
            questions.add("What is the difference between training data, validation data and test data?");
            questions.add("What is cross-validation and why is it useful?");
            questions.add("How do you evaluate a classification model?");
            questions.add("What is the difference between precision, recall and F1-score?");
            questions.add("What is the difference between linear regression and logistic regression?");
            questions.add("How does a decision tree work?");
            questions.add("What is clustering and when would you use it?");
            questions.add("What are NumPy and Pandas used for in Machine Learning?");
        }


        // ==========================================
        // DATA ANALYST
        // ==========================================

        else if (role.contains("data analyst")) {

            questions.add("What is data analysis?");
            questions.add("What is the difference between structured and unstructured data?");
            questions.add("What is data cleaning and why is it important?");
            questions.add("How do you handle missing values in a dataset?");
            questions.add("What is SQL and why is it important for data analysts?");
            questions.add("What is the difference between WHERE and HAVING?");
            questions.add("What are SQL joins? Explain the different types.");
            questions.add("What is the difference between GROUP BY and ORDER BY?");
            questions.add("What is Pandas and how is it used in data analysis?");
            questions.add("How would you explain insights from a dataset to a non-technical person?");
        }


        // ==========================================
        // BACKEND DEVELOPER
        // ==========================================

        else if (role.contains("backend")) {

            questions.add("What is backend development?");
            questions.add("What is a REST API?");
            questions.add("Explain the difference between GET, POST, PUT and DELETE.");
            questions.add("What is the difference between authentication and authorization?");
            questions.add("How does a backend application communicate with a database?");
            questions.add("What is dependency injection?");
            questions.add("How do you handle exceptions in a backend application?");
            questions.add("What is the purpose of HTTP status codes?");
            questions.add("What is database normalization?");
            questions.add("How would you improve the performance of a backend API?");
        }


        // ==========================================
        // FRONTEND DEVELOPER
        // ==========================================

        else if (role.contains("frontend")) {

            questions.add("What is HTML and why is it used?");
            questions.add("What is CSS and how does it style a webpage?");
            questions.add("What is JavaScript?");
            questions.add("What is the difference between let, const and var?");
            questions.add("What is the DOM?");
            questions.add("What is responsive web design?");
            questions.add("What is the difference between Flexbox and Grid?");
            questions.add("How does JavaScript handle asynchronous operations?");
            questions.add("What are APIs and how does a frontend application consume an API?");
            questions.add("How would you improve the performance of a web page?");
        }


        // ==========================================
        // FULL STACK DEVELOPER
        // ==========================================

        else if (role.contains("full stack")) {

            questions.add("What is full-stack development?");
            questions.add("Explain the difference between frontend and backend development.");
            questions.add("What is the DOM in JavaScript?");
            questions.add("What is a REST API?");
            questions.add("How does a frontend communicate with a backend?");
            questions.add("What is authentication and authorization?");
            questions.add("How do you connect a backend application to a database?");
            questions.add("What is database normalization?");
            questions.add("What is Git and why is it important for development?");
            questions.add("How would you deploy a full-stack web application?");
        }


        // ==========================================
        // SOFTWARE ENGINEER / DEVELOPER
        // ==========================================

        else if (role.contains("software engineer")
                || role.contains("software developer")) {

            questions.add("Explain the main principles of Object-Oriented Programming.");
            questions.add("What are data structures and why are they important?");
            questions.add("What is the difference between an array and a linked list?");
            questions.add("What is time complexity?");
            questions.add("What is a REST API?");
            questions.add("What is database normalization?");
            questions.add("What is Git and why is it used?");
            questions.add("What is the difference between authentication and authorization?");
            questions.add("How do you debug a software application?");
            questions.add("How would you design a scalable software application?");
        }


        // ==========================================
        // JOB DESCRIPTION BASED QUESTIONS
        // ==========================================

        if (job.contains("sql") || job.contains("mysql")
                || job.contains("database")) {

            questions.add(
                    "What is the difference between a primary key and a foreign key?"
            );

            questions.add(
                    "Explain INNER JOIN, LEFT JOIN and RIGHT JOIN with examples."
            );
        }

        if (job.contains("spring boot") || job.contains("spring")) {

            questions.add(
                    "What is Spring Boot and what advantages does it provide?"
            );

            questions.add(
                    "What is the difference between @Controller and @RestController?"
            );
        }

        if (job.contains("rest api") || job.contains("rest api")) {

            questions.add(
                    "How would you design and test a REST API?"
            );
        }

        if (job.contains("docker")) {

            questions.add(
                    "What is Docker and why is it useful for application deployment?"
            );
        }

        if (job.contains("aws")) {

            questions.add(
                    "What is cloud computing and how can AWS be used to deploy an application?"
            );
        }

        if (job.contains("react")) {

            questions.add(
                    "What is React and what are components in React?"
            );
        }

        if (job.contains("pandas") || job.contains("numpy")) {

            questions.add(
                    "How are Pandas and NumPy used in a data or machine learning project?"
            );
        }

        if (job.contains("machine learning")) {

            questions.add(
                    "Describe a machine learning project you have worked on and explain your approach."
            );
        }


        // ==========================================
        // RESUME / PROJECT QUESTIONS
        // ==========================================

        if (resume.contains("project")) {

            questions.add(
                    "Explain the most important project mentioned in your resume."
            );

            questions.add(
                    "What was your exact contribution to that project?"
            );

            questions.add(
                    "What technical challenges did you face in your project and how did you solve them?"
            );
        }


        // ==========================================
        // HR QUESTIONS
        // ==========================================

        questions.add("Tell me about yourself.");

        questions.add(
                "Why are you interested in the " + jobRole + " role?"
        );

        questions.add(
                "Why should we hire you for this role?"
        );

        questions.add(
                "What are your strengths and weaknesses?"
        );

        questions.add(
                "Where do you see yourself in the next five years?"
        );


        // ==========================================
        // REMOVE DUPLICATES
        // ==========================================

        return questions.stream()
                .distinct()
                .limit(25)
                .toList();
    }
}