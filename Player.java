/**
 * @author
 * CSC 331
 * Date: 11/08/2025
 * Purpose: create a player class
 */
public class Player
{

    //attributes
    private int name;
    private int points;


    /**
     * Constructor for the attributes
     * @param name (int)
     * @param points (int)
     */
    public Player(int name, int points) {
        this.name = name;
        this.points = points;

    }

    //Getters/Accessors

    /**
     * Method to get the name
     * @return name (int)
     */
    public int getName(){
        return name;
    }

    /**
     * Method to get their points
     * @return points (int)
     */
    public int getPoints(){
        return points;
    }

    //Setters/Mutators

    /**
     * Method to set the name
     * @param name (int)
     */
    public void setName(int name){
        this.name = name;
    }

    /**
     * Method to set their points
     * @param points (int)
     */
    public void setPoints(int points){this.points = points;}

    /**
     * Method to add to their points
     * @param Value (int)
     */
    public void addPoints(int Value)
    {
        points += Value;
    }

}
