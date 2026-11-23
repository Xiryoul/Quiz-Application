public class TrueFalseQuestion extends Question {

    private boolean correctAnswer;

    public TrueFalseQuestion(String text, boolean correctAnswer) {
        super(text);

        this.correctAnswer = correctAnswer;
    }

    @Override
    public boolean checkAnswer(String answer) {
        if (answer == null) {
            return false;
        }

        String studentAnswer = answer.trim();

        if (studentAnswer.equalsIgnoreCase("true")) {
            return correctAnswer == true;
        }

        if (studentAnswer.equalsIgnoreCase("false")) {
            return correctAnswer == false;
        }

        return false;
    }
}
