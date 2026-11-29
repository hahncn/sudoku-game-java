/*
 * Name: Claudia Hahn
 * Date: Nov. 8th, 2026
 * Class; CSE 271B
 * Description: This is part of Project 3. This class will help define
 * characteristics of the Puzzle subclasses.
 */

/**
 * The Puzzle class is an abstract class that represents all kinds of Puzzles,
 * such as Sudoku, and contains name and mistakes instance properties
 */
public abstract class Puzzle {
    
    // =========================================== Instance Properties
    private String name;
    private int mistakes;
    
    // =========================================== Constructor
    
    /**
     * Workhorse constructor that sets Puzzle name and number of mistakes 
     * user has made on this Puzzle.
     * @param name the name of the Puzzle
     * @param mistakes number of mistakes made in the Puzzle
     */
    public Puzzle(String name, int mistakes) {
        this.setName(name);
        this.setMistakes(mistakes);
        
    }

    // ============================================ Getters & Setters
    /**
     * Retrieves the name of the puzzle
     * @return name of the puzzle
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the puzzle
     * @param name the name of the puzzle
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Retrieves the number of mistakes the user has made on this Puzzle
     * @return the number of mistakes as an int
     */
    public int getMistakes() {
        return mistakes;
    }

    /**
     * Sets the number of mistakes the user has made
     * @param mistakes number of mistakes made in the Puzzle
     */
    public void setMistakes(int mistakes) {
        this.mistakes = mistakes;
    }
    
    // ============================================ Methods
    
    /**
     * Abstract method that should display the puzzle.
     * @param board the 2D array describing this Sudoku game
     */
    public abstract void displayPuzzle(int[][] board);
    
    /**
     * Abstract method that should check if the move made was correct or not.
     * @param r
     * @param c
     * @param val
     * @return true if the move was correct, false if not
     */
    public abstract boolean checkMove(int r, int c, int val);
    

}
