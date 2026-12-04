
import java.util.Scanner;


public class ConsoleQuizApp {

    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        
        QuizManage quiz = new QuizManage();

        
        String[] options = {"Basketball", "Football", "Tennis ball"};

       
        quiz.addQuestion(new MultipleChoiceQuestion(
            "Which ball is used to play soccer?", options, 2
        ));

        
        quiz.addQuestion(new TrueFalseQuestion(
            "A week has eight days.", false
        ));

       
        quiz.addQuestion(new ShortAnswerQuestion(
            "What planet do we live on?", "Earth"
        ));

        String[] answers = new String[3];

        
        System.out.println("Welcome to our quiz!");

        
        System.out.println();

        
        System.out.println(quiz.getQuestion(0).getText());

        
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }

        
        System.out.print("Choose an option number: ");
        answers[0] = input.nextLine();

        
        System.out.println();
        System.out.println(quiz.getQuestion(1).getText());
        System.out.print("Type true or false: ");
        answers[1] = input.nextLine();

        
        System.out.println();
        System.out.println(quiz.getQuestion(2).getText());
        System.out.print("Type your answer: ");
        answers[2] = input.nextLine();

        
        int score = quiz.calculateScore(answers);

        
        System.out.println();
        System.out.println("Your score: " + score + " out of 3");

        
        input.close();
    }
}
