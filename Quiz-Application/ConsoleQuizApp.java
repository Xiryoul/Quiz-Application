// Scanner lets the program read answers typed into the console (terminal).
import java.util.Scanner;

// MAIN APPLICATION: Creates the questions, asks them, and displays the score.
public class ConsoleQuizApp {

    // "main" is where Java starts running this console program.
    public static void main(String[] args) {
        // Read user input from the keyboard (System.in).
        Scanner input = new Scanner(System.in);

        // Create an empty quiz manager that will store our questions.
        QuizManage quiz = new QuizManage();

        // Make a String array holding the three multiple-choice options.
        String[] options = {"Basketball", "Football", "Tennis ball"};

        // Create question 1 (multiple choice) and add it to the quiz.
        // Correct option number is 2 (Football).
        quiz.addQuestion(new MultipleChoiceQuestion(
            "Which ball is used to play soccer?", options, 2
        ));

        // Create question 2 (true/false) and add it to the quiz.
        // "A week has eight days" is false.
        quiz.addQuestion(new TrueFalseQuestion(
            "A week has eight days.", false
        ));

        // Create question 3 (short answer) and add it to the quiz.
        // The stored correct answer is "Earth".
        quiz.addQuestion(new ShortAnswerQuestion(
            "What planet do we live on?", "Earth"
        ));

        // Reserve three places to store the student's typed answers.
        // answers[0] = first answer; answers[1] = second; answers[2] = third.
        String[] answers = new String[3];

        // Show a welcome message in the terminal.
        System.out.println("Welcome to our quiz!");

        // Print a blank line to make the output easier to read.
        System.out.println();

        // Show the text of the first question.
        // getQuestion(0) gets the FIRST question because indexes begin at zero.
        System.out.println(quiz.getQuestion(0).getText());

        // Print the three multiple-choice options one by one.
        // "i + 1" displays choice numbers as 1, 2, 3 instead of 0, 1, 2.
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }

        // Ask the student to choose a number, then save their response.
        System.out.print("Choose an option number: ");
        answers[0] = input.nextLine();

        // Show the second question and ask for true or false.
        System.out.println();
        System.out.println(quiz.getQuestion(1).getText());
        System.out.print("Type true or false: ");
        answers[1] = input.nextLine();

        // Show the third question and ask the student to type a word.
        System.out.println();
        System.out.println(quiz.getQuestion(2).getText());
        System.out.print("Type your answer: ");
        answers[2] = input.nextLine();

        // Send all three answers to QuizManage for grading.
        int score = quiz.calculateScore(answers);

        // Print the final score. The quiz has three questions.
        System.out.println();
        System.out.println("Your score: " + score + " out of 3");

        // Close the input reader because we are done asking questions.
        input.close();
    }
}
