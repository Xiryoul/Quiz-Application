// ArrayList is a growable list that lets us keep several questions together.
import java.util.ArrayList;

// QUIZ MANAGER: Stores questions and calculates the student's final score.
public class QuizManage {

    // Holds Question objects. Because of inheritance, it can also hold all
    // three child types: multiple choice, true/false, and short answer.
    private ArrayList<Question> questions;

    // CONSTRUCTOR: Creates the empty question list when a quiz starts.
    public QuizManage() {
        questions = new ArrayList<>();
    }

    // Adds one question to the quiz. "void" means it returns no value.
    public void addQuestion(Question question) {
        // "null" means there is no question object to add.
        if (question != null) {
            // Add the question to the end of our list.
            questions.add(question);
        }
    }

    // Returns a question at the requested position (index).
    // Indexes start at 0: 0 = first question, 1 = second, 2 = third.
    public Question getQuestion(int index) {
        return questions.get(index);
    }

    // Returns the number of questions in the list.
    public int getQuestionCount() {
        return questions.size();
    }

    // Grades an array of student answers and returns the number correct.
    public int calculateScore(String[] answers) {
        // Start with zero correct answers.
        int score = 0;

        // If no answers array was provided, return zero points.
        if (answers == null) {
            return score;
        }

        // Check the questions one at a time, only while BOTH arrays have an item.
        // "i++" moves to the next position after each check.
        for (int i = 0; i < questions.size() && i < answers.length; i++) {
            // Get the current question from the list.
            Question question = questions.get(i);

            // Get the student's answer at the same position.
            String studentAnswer = answers[i];

            // POLYMORPHISM: Java calls the correct child's checkAnswer() method
            // depending on whether this is multiple choice, true/false, or short answer.
            if (question.checkAnswer(studentAnswer)) {
                // One correct answer means one more point.
                score++;
            }
        }

        // Give the total score back to the console application.
        return score;
    }
}
