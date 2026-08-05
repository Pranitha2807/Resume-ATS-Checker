import java.io.File;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        String[] requiredSkills = {
                "Java",
                "Spring Boot",
                "MySQL",
                "HTML",
                "CSS"
        };

        int found = 0;

        try {

            File file = new File("resume.txt");
            Scanner sc = new Scanner(file);

            String data = "";

            while (sc.hasNextLine()) {
                data += sc.nextLine().toLowerCase() + " ";
            }

            sc.close();

            System.out.println("===== ATS REPORT =====\n");

            for (String skill : requiredSkills) {

                if (data.contains(skill.toLowerCase())) {
                    found++;
                } else {
                    System.out.println("Missing: " + skill);
                }

            }

            int score = (found * 100) / requiredSkills.length;

            System.out.println("\nSkills Found: " + found + "/" + requiredSkills.length);
            System.out.println("ATS Score: " + score + "%");

            if (score >= 80) {
                System.out.println("Status: PASS");
                System.out.println("Grade: A");
                System.out.println("Resume Strength: Strong");
            }
            else if (score >= 60) {
                System.out.println("Status: PASS");
                System.out.println("Grade: B");
                System.out.println("Resume Strength: Good");
            }
            else {
                System.out.println("Status: FAIL");
                System.out.println("Grade: C");
                System.out.println("Resume Strength: Needs Improvement");
            }

            System.out.println("\nSuggestions:");

            if (!data.contains("css"))
                System.out.println("- Add CSS to your resume.");

            if (!data.contains("spring boot"))
                System.out.println("- Include Spring Boot experience.");

            System.out.println("- Add more software development projects.");
            System.out.println("- Keep your GitHub portfolio updated.");

        }
        catch (Exception e) {
            System.out.println("Error reading resume file.");
        }

    }

}