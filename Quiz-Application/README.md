# Java Quiz Application

A three-question console quiz with multiple-choice, true/false, and short-answer questions. Enter an answer at each prompt to see your score out of three.

## Run the quiz

With a Java Development Kit (JDK) installed, open a terminal in the folder containing the six Java files and run:

```sh
javac *.java
java ConsoleQuizApp
```

## How it works

`ConsoleQuizApp` reads the answers. `QuizManage` calculates the score by calling each question's `checkAnswer` method. The three subclasses of `Question` each implement that method for their own answer format.


Video presentation: https://youtu.be/BblXJDCTuoA
