# QuizMaster

QuizMaster is a three-question Java quiz with multiple-choice, true/false, and short-answer questions. In the JavaFX app, select **Start Quiz**, answer each question, and select **Next** to see your final score. **Play Again** starts another round. The console version uses a different set of questions and the same scoring logic.

![The first question in QuizMaster shows a progress bar, four World Cup answer choices, and a Next button.](docs/quiz-question.png)

## Run the quiz

With a Java Development Kit (JDK) installed, open a terminal in the folder containing the six Java files and run:

```sh
javac *.java
java ConsoleQuizApp
```

## How scoring works

- **Each question grades its own answer.** The abstract `Question` class stores the prompt and declares `checkAnswer`. Each subclass defines what counts as correct. For example, a multiple-choice question compares the displayed option number, while a short-answer question trims spaces and ignores capitalization.
- **Both interfaces use one scoring method.** The GUI and console collect answers in question order. `QuizManage.calculateScore` pairs each answer with its question and calls that question’s `checkAnswer` method.
- **Choice labels stay consistent.** `MultipleChoiceQuestion` copies the options array when it receives it and when `getOptions()` returns it. A caller can edit its copy without changing the choices stored in the question.

[View the UML class diagram](docs/class-diagram.md)

Video presentation: https://youtu.be/BblXJDCTuoA
