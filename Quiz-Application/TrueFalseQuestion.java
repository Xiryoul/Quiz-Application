// CHILD CLASS: Inherits the question text and getText() from Question.
public class TrueFalseQuestion extends Question {

    // "boolean" can store only true or false.
    private boolean correctAnswer;

    // CONSTRUCTOR: Receives the question wording and the correct true/false value.
    public TrueFalseQuestion(String text, boolean correctAnswer) {
        // Pass the question wording to the parent class to store it.
        super(text);

        // Save the correct true/false answer in this object.
        this.correctAnswer = correctAnswer;
    }

    // Provides this child class's answer-checking method.
    @Override
    public boolean checkAnswer(String answer) {
        // No answer means the student is not correct.
        if (answer == null) {
            return false;
        }

        // Remove extra spaces at the beginning or end.
        String studentAnswer = answer.trim();

        // If the student typed "true" (in any capitalization)...
        if (studentAnswer.equalsIgnoreCase("true")) {
            // Return true only if the stored correct answer is also true.
            return correctAnswer == true;
        }

        // If the student typed "false" (in any capitalization)...
        if (studentAnswer.equalsIgnoreCase("false")) {
            // Return true only if the stored correct answer is also false.
            return correctAnswer == false;
        }

        // Anything besides "true" or "false" is not an accepted answer.
        return false;
    }
}
