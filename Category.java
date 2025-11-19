
/**
 * Start of Category class.
 */
import java.util.List;

public class Category {
    private String name;//simple parameter for the cat. name
    private List<Question> questions; //simple list for storing questions <Question> means it can only hold Question objects.

    public Category(String name, List questions)
    { 
        this.name = name;
        this.questions = questions; 
        
    }

    public Question getQ(int index)
    {
        return questions.get(index-1);
    }

    public String getName(){
        return name;
    }

    //my idea here, using the question list, takes the question object as "q"-
    //which will be the question passed in through the main driver.
    public void addQuestion(Question q) {
        questions.add(q); //(list defined above).add(question object)
    }

    public List<Question> getList()
    {
        return questions;
    }

    /**
     * Removes the question from the list
     * The index is the question's value divided by 100, which should be obtained elsewhere
     * (This doesn't work right now btw)
     * @param questionIndex
     */
    public void removeQuestion(int questionIndex)
    {
        questions.remove(questionIndex);
    }

}
