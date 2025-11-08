/**
 * Start of Category class.
 */
import java.util.List;

public class Category {
    private String name;//simple parameter for the cat. name
    private List<Question> questions; //simple list for storing questions <Question> means it can only hold Question objects.

    //etc.. (contructor, other methods if needed)

    //my idea here, using the question list, takes the question object as "q"-
    //which will be the question passed in through the main driver.
    public void addQuestion(Question q) {
        questions.add(q); //(list defined above).add(question object)
    }
}
