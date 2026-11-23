
public class MultipleChoiceQuestion extends Question {

   
    private String[] options;

    
    private int correctAnswer;

    
    public MultipleChoiceQuestion(String text, String[] options, int correctAnswer) {
        
        super(text);

        
        this.options = options.clone();

        
        this.correctAnswer = correctAnswer;
    }

    
    public String[] getOptions() {
        
        return options.clone();
    }

    
    @Override
    public boolean checkAnswer(String answer) {
        
        if (answer == null) {
            return false;
        }

        
        String studentAnswer = answer.trim();

        
        String correctOption = String.valueOf(correctAnswer);

       
        return studentAnswer.equals(correctOption);
    }
}
