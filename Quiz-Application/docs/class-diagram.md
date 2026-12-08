# QuizMaster class diagram

The hollow triangle points to the parent class. The hollow diamond marks the manager that holds the questions. Both interfaces create quiz questions and use the manager to score answers.

```mermaid
classDiagram
    direction TB
    class Question {
        <<abstract>>
        -String text
        +getText() String
        +checkAnswer(String answer) boolean*
    }
    class MultipleChoiceQuestion {
        -String[] options
        -int correctAnswer
        +getOptions() String[]
        +checkAnswer(String answer) boolean
    }
    class TrueFalseQuestion {
        -boolean correctAnswer
        +checkAnswer(String answer) boolean
    }
    class ShortAnswerQuestion {
        -String correctAnswer
        +checkAnswer(String answer) boolean
    }
    class QuizManage {
        -ArrayList~Question~ questions
        +addQuestion(Question question) void
        +getQuestion(int index) Question
        +getQuestionCount() int
        +calculateScore(String[] answers) int
    }
    class QuizGUI {
        +start(Stage) void
        ~showQuestion() void
        ~results() void
    }
    class ConsoleQuizApp {
        +main(String[] args) void$
    }
    Application <|-- QuizGUI
    QuizGUI --> QuizManage : stores
    ConsoleQuizApp ..> QuizManage : uses
    QuizManage o-- "0..*" Question : holds in order
    Question <|-- MultipleChoiceQuestion
    Question <|-- TrueFalseQuestion
    Question <|-- ShortAnswerQuestion
```
