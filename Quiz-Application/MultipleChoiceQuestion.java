// CHILD CLASS: "extends Question" means this class inherits from Question.
public class MultipleChoiceQuestion extends Question {

    // Stores the answer choices in an array of text values.
    // Example: {"Basketball", "Football", "Tennis ball"}
    private String[] options;

    // Stores the correct choice as a number (for example, 2).
    private int correctAnswer;

    // CONSTRUCTOR: Sets up the question, its options, and its correct choice.
    public MultipleChoiceQuestion(String text, String[] options, int correctAnswer) {
        // Calls the parent's constructor so Question stores the question text.
        super(text);

        // Makes a separate copy of the choices instead of reusing the original array.
        this.options = options.clone();

        // "this.correctAnswer" is the object's field; the value comes from the parameter.
        this.correctAnswer = correctAnswer;
    }

    // GETTER: Returns the answer choices to other code.
    public String[] getOptions() {
        // Return a copy so callers cannot change our stored array directly.
        return options.clone();
    }

    // @Override means we are providing the version of checkAnswer required by Question.
    @Override
    public boolean checkAnswer(String answer) {
        // If no answer was supplied (null), count it as incorrect.
        if (answer == null) {
            return false;
        }

        // Remove spaces at the beginning and end of what the student typed.
        String studentAnswer = answer.trim();

        // Convert the correct option number from an int to a String.
        // Example: the number 2 becomes the text "2".
        String correctOption = String.valueOf(correctAnswer);

        // "equals" checks whether the two text values match exactly.
        // Example: "2" equals "2" -> true; "1" equals "2" -> false.
        return studentAnswer.equals(correctOption);
    }
}
