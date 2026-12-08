import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.*;

public class QuizGUI extends Application {

    QuizManage quiz = new QuizManage();
    VBox root = new VBox(15);
    int current = 0;
    String[] answers;

    public void start(Stage stage) {

        quiz.addQuestion(new MultipleChoiceQuestion(
            "Which country won the 2022 World Cup?",
            new String[]{"Brazil", "France", "Argentina", "Germany"}, 3));

        quiz.addQuestion(new TrueFalseQuestion(
            "Java supports inheritance.", true));

        quiz.addQuestion(new ShortAnswerQuestion(
            "What is the capital of France?", "Paris"));

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: white;");

        stage.setTitle("QuizMaster");
        stage.setScene(new Scene(root, 500, 400));

        home();
        stage.show();
    }

    void home() {
        Label title = new Label("QuizMaster");
        title.setStyle("-fx-font-size: 30; -fx-text-fill: #1565D8;");

        Button start = button("Start Quiz");
        start.setOnAction(e -> {
            current = 0;
            answers = new String[quiz.getQuestionCount()];
            showQuestion();
        });

        root.getChildren().setAll(title, start);
    }

    void showQuestion() {
        Question q = quiz.getQuestion(current);
        Label question = new Label(q.getText());
        question.setWrapText(true);

        ProgressBar progress = new ProgressBar(
            (double)(current + 1) / quiz.getQuestionCount());

        Label number = new Label("Question " + (current + 1)
            + " of " + quiz.getQuestionCount());

        root.getChildren().setAll(number, progress, question);

        ToggleGroup group = new ToggleGroup();
        TextField input = new TextField();

        if (q instanceof ShortAnswerQuestion) {
            root.getChildren().add(input);
        } else {
            String[] options;

            if (q instanceof MultipleChoiceQuestion)
                options = ((MultipleChoiceQuestion) q).getOptions();
            else
                options = new String[]{"True", "False"};

            for (int i = 0; i < options.length; i++) {
                RadioButton rb = new RadioButton(options[i]);
                rb.setToggleGroup(group);
                rb.setUserData(q instanceof MultipleChoiceQuestion
                    ? String.valueOf(i + 1) : options[i].toLowerCase());
                root.getChildren().add(rb);
            }
        }

        Button next = button("Next");

        next.setOnAction(e -> {
            if (q instanceof ShortAnswerQuestion) {
                if (input.getText().trim().isEmpty()) return;
                answers[current] = input.getText();
            } else {
                if (group.getSelectedToggle() == null) return;
                answers[current] = group.getSelectedToggle()
                                        .getUserData().toString();
            }

            current++;

            if (current < quiz.getQuestionCount())
                showQuestion();
            else
                results();
        });

        root.getChildren().add(next);
    }

    void results() {
        int score = quiz.calculateScore(answers);
        Label result = new Label("Score: " + score
            + "/" + quiz.getQuestionCount());

        Button restart = button("Play Again");
        restart.setOnAction(e -> home());

        root.getChildren().setAll(
            new Label("Quiz Complete!"), result, restart);
    }

    Button button(String text) {
        Button b = new Button(text);
        b.setStyle("-fx-background-color: #1565D8; -fx-text-fill: white;");
        return b;
    }

    public static void main(String[] args) {
        launch(args);
    }
}