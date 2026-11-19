// PARENT CLASS: All question types share the features defined here.
// "abstract" means we do not create a plain Question object directly.
public abstract class Question {

    // PRIVATE FIELD: Stores the words of the question, such as "What is 2 + 2?"
    // "private" protects this field from direct access by other classes.
    private String text;

    // CONSTRUCTOR: Runs when a child question object is created.
    // The parameter "text" is the question wording being passed in.
    public Question(String text) {
        // "this.text" is the object's field; "text" is the constructor parameter.
        this.text = text;
    }

    // GETTER: Lets other classes read the question's text.
    public String getText() {
        // "return" sends the stored question text back to the caller.
        return text;
    }

    // ABSTRACT METHOD: Every child class MUST write its own answer checker.
    // "boolean" means the result is true (correct) or false (incorrect).
    // "String answer" is the student's answer passed into the method.
    public abstract boolean checkAnswer(String answer);
}
