import java.util.*;

class Question {
    String questionText;
    String[] options;
    int correctAnswer; // store index (1-based)

    Question(String questionText, String[] options, int correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Create questions
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("Which language is used for Android development?",
                new String[]{"1. Python", "2. Java", "3. C++", "4. Ruby"}, 2));
        questions.add(new Question("Which company developed Java?",
                new String[]{"1. Sun Microsystems", "2. Microsoft", "3. Google", "4. Apple"}, 1));
        questions.add(new Question("Which keyword is used to inherit a class in Java?",
                new String[]{"1. super", "2. extends", "3. this", "4. implements"}, 2));

        int score = 0;

        // Step 2: Loop through questions
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("\nQ" + (i + 1) + ": " + q.questionText);
            for (String option : q.options) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (1-4): ");
            int answer = sc.nextInt();

            if (answer == q.correctAnswer) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + q.correctAnswer);
            }
        }

        // Step 3: Show final score
        System.out.println("\nYour final score: " + score + "/" + questions.size());
        sc.close();
    }
}
