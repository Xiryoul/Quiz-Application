// CHILD CLASS: Inherits common question features from Question.
public class ShortAnswerQuestion extends Question {

    // The correct answer is text, like "Earth", instead of a number or boolean.
    private String correctAnswer;

    // CONSTRUCTOR: Receives the question wording and the correct text answer.
    public ShortAnswerQuestion(String text, String correctAnswer) {
        // Ask the parent constructor to store the question wording.
        super(text);

        // Store the correct answer without extra spaces at either end.
        this.correctAnswer = correctAnswer.trim();
    }

    // Provides the short-answer version of the parent's checkAnswer() method.
    @Override
    public boolean checkAnswer(String answer) {
        // If nothing was supplied, the answer is incorrect.
        if (answer == null) {
            return false;
        }

        // Remove spaces at the beginning and end of the student's response.
        String studentAnswer = answer.trim();

        // Compare the student's text with the correct text.
        // Ignore uppercase vs lowercase: "EARTH" and "Earth" count as equal.
        // Other word differences still matter ("Planet Earth" != "Earth").
        return correctAnswer.equalsIgnoreCase(studentAnswer);
    }
}
