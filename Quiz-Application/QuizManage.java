import java.util.ArrayList;

public class QuizManage {

    private ArrayList<Question> questions;

    public QuizManage() {
        questions = new ArrayList<>();
    }

    public void addQuestion(Question question) {
        if (question != null) {
            questions.add(question);
        }
    }

    public Question getQuestion(int index) {
        return questions.get(index);
    }

    public int getQuestionCount() {
        return questions.size();
    }

    public int calculateScore(String[] answers) {
        int score = 0;

        if (answers == null) {
            return score;
        }

        for (int i = 0; i < questions.size() && i < answers.length; i++) {
            Question question = questions.get(i);

            String studentAnswer = answers[i];

            if (question.checkAnswer(studentAnswer)) {
                score++;
            }
        }

        return score;
    }
}
