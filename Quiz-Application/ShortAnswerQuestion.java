public class ShortAnswerQuestion extends Question {

    private String correctAnswer;

    public ShortAnswerQuestion(String text, String correctAnswer) {
        super(text);

        this.correctAnswer = correctAnswer.trim();
    }

    @Override
    public boolean checkAnswer(String answer) {
        if (answer == null) {
            return false;
        }

        String studentAnswer = answer.trim();

        return correctAnswer.equalsIgnoreCase(studentAnswer);
    }
}
