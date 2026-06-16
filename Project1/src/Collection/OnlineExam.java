package Collection;

import java.util.*;

// -------- MODEL CLASS --------
class Question {
    String question;
    String[] options;
    int answer; // correct option number

    Question(String question, String[] options, int answer) {
        this.question = question;
        this.options = options;
        this.answer = answer;
    }
}

// -------- MAIN CLASS --------
public class OnlineExam {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Question> questions = new ArrayList<>();

        // Adding questions
        questions.add(new Question(
                "What is Java?",
                new String[]{"Programming Language", "OS", "Browser", "Database"},
                1));

        questions.add(new Question(
                "Which collection allows duplicates?",
                new String[]{"Set", "Map", "List", "TreeMap"},
                3));

        questions.add(new Question(
                "Which keyword is used to inherit a class?",
                new String[]{"super", "this", "extends", "implements"},
                3));

        int score = 0;

        System.out.println("==== ONLINE EXAMINATION STARTED ====");

        // Display questions and accept answers
        for (int i = 0; i < questions.size(); i++) {

            Question q = questions.get(i);
            System.out.println("\nQ" + (i + 1) + ": " + q.question);

            for (int j = 0; j < q.options.length; j++) {
                System.out.println((j + 1) + ". " + q.options[j]);
            }

            System.out.print("Enter your answer (1-4): ");
            int userAnswer = sc.nextInt();

            if (userAnswer == q.answer) {
                score++;
            }
        }

        // Calculate score
        System.out.println("\n==== EXAM COMPLETED ====");
        System.out.println("Total Questions : " + questions.size());
        System.out.println("Correct Answers : " + score);
        System.out.println("Score           : " + score + "/" + questions.size());

        sc.close();
    }
}