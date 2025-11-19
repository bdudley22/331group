
/**
 * @author
 * CSC 331
 * Date: 11/08/2025
 * Purpose: create a question class
 */
public class Question {

    //attributes
    private int value;
    private String question;
    private String answer;


    /**
     * Constructor for the attributes
     * @param value (int)
     * @param question (String)
     * @param answer (String)
     */
    public Question(int value, String question, String answer) {
        this.value = value;
        this.question = question;
        this.answer = answer;
    }


    //Getters/Accessors

    /**
     * Method to get the value ($)
     * @return value (int)
     */
    public int getValue(){
        return value;
    }

    /**
     * Method to get the question
     * @return question (String)
     */
    public String getQuestion(){
        return question;
    }

    /**
     * Method to get the answer
     * @return answer (String)
     */
    public String getAnswer(){
        return answer;
    }

    //Setters/Mutators

    /**
     * Method to set the value ($)
     * @param value (int)
     */
    public void setValue(int value){
        this.value = value;
    }

    /**
     * Method to set the question
     * @param question (String)
     */
    public void setQuestion(String question){
        this.question = question;
    }

    /**
     * Method to set the answer
     * @param answer (String)
     */
    public void setAnswer(String answer){
        this.answer = answer;
    }
}
