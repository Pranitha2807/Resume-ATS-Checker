import java.io.File;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        File file = new File("resume.txt");
        Scanner sc = new Scanner(file);

        String resumeText = "";

        while (sc.hasNextLine()) {
            resumeText += sc.nextLine() + " ";
        }

        sc.close();

        String[] skills = {
                "Java",
                "Spring Boot",
                "MySQL",
                "HTML",
                "CSS"
        };

        int foundSkills = 0;

        System.out.println("=== ATS REPORT ===");

        for (String skill : skills) {

            if (resumeText.contains(skill)) {
                foundSkills++;
            } else {
                System.out.println("Missing: " + skill);
            }
        }

        int score = (foundSkills * 100) / skills.length;

        System.out.println("Skills Found: " + foundSkills + "/" + skills.length);
        System.out.println("ATS Score: " + score + "%");

        if (score >= 70) {
            System.out.println("Status: PASS");
        } else {
            System.out.println("Status: FAIL");
        }

        // Grade
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 75) {
            System.out.println("Grade: B");
        } else if (score >= 60) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: D");
        }

        // Resume Strength
        if (score >= 80) {
            System.out.println("Resume Strength: Strong");
        } else if (score >= 60) {
            System.out.println("Resume Strength: Average");
        } else {
            System.out.println("Resume Strength: Weak");
        }

        // Suggestions
        System.out.println("\nSuggestions:");

        for (String skill : skills) {
            if (!resumeText.contains(skill)) {
                System.out.println("- Add " + skill + " to your resume");
            }
        }
    }
}