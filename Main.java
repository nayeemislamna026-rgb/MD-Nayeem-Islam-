
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
                "1. Java কোন ধরনের ভাষা?",
                "2. JVM এর পূর্ণরূপ কি?",
                "3. 2 + 2 = ?",
                "4. HTML কি?",
                "5. Java কে তৈরি করেছে?"
        };

        String[][] options = {
                {"A. Object Oriented", "B. Procedural", "C. Machine Level", "D. Assembly"},
                {"A. Java Very Machine", "B. Java Virtual Machine", "C. Joint Virtual Model", "D. None"},
                {"A. 3", "B. 4", "C. 5", "D. 6"},
                {"A. Programming Language", "B. Markup Language", "C. Database", "D. OS"},
                {"A. Microsoft", "B. Apple", "C. Sun Microsystems", "D. Google"}
        };

        char[] answers = {'A', 'B', 'B', 'B', 'C'};

        int score = 0;

        System.out.println("===== ONLINE EXAM SYSTEM =====\n");

        for (int i = 0; i < questions.length; i++) {

            System.out.println(questions[i]);

            for (String opt : options[i]) {
                System.out.println(opt);
            }

            System.out.print("Your Answer (A/B/C/D): ");
            char userAns = sc.next().toUpperCase().charAt(0);

            if (userAns == answers[i]) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! Correct Answer: " + answers[i] + "\n");
            }
        }

        System.out.println("===== RESULT =====");
        System.out.println("Your Score: " + score + " / " + questions.length);

        if (score == 5) {
            System.out.println("Excellent 🔥");
        } else if (score >= 3) {
            System.out.println("Good 👍");
        } else {
            System.out.println("Need Improvement 📚");
        }
    }
}