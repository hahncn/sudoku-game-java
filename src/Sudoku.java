/*
 * Name: Claudia Hahn
 * Class: CSE 271B
 * Date: November 10th, 2026
 * This program is part of Project 3, which aims to create a playable 
 * Sudoku minigame.
 */

/**
 * The Sudoku class is a subclass of the Puzzle class, and implements additional
 * instance properties.
 */
public class Sudoku extends Puzzle {

    // =============================== Instance Properties
    private String level;
    private int[][] startBoard;
    private int[][] currBoard;
    private int[][] solvedBoard;

    // ================================ Constructors
    /**
     * Workhorse constructor that initializes all Sudoku instance properties.
     * 
     * @param name the name of this Puzzle
     * @param mistakes number of mistakes made in this Puzzle
     * @param level the level of this Sudoku game
     * @param startBoard 2D array of the starting Sudoku board
     * @param solvedBoard 2D array of the solved Sudoku board
     */
    public Sudoku(String name, int mistakes, String level, int[][] startBoard, int[][] solvedBoard) {
        // calls Puzzle constructor
        super(name, mistakes);
        this.setLevel(level);
        this.setStartBoard(startBoard);
        this.setCurrBoard(startBoard);
        this.setSolvedBoard(solvedBoard);

    }

    /**
     * Partial constructor that takes in only the starting and solved board, and
     * calls the workhorse.
     * 
     * @param startBoard 2D array of the starting Sudoku board
     * @param solvedBoard 2D array of the solved Sudoku board
     */
    public Sudoku(int[][] startBoard, int[][] solvedBoard) {
        this("Sudoku", 0, "Easy", startBoard, solvedBoard);

    }

    // ================================= Getters & Setters
    /**
     * Retrieves the level of the Sudoku puzzle.
     * 
     * @return the level of the Sudoku puzzle.
     */
    public String getLevel() {
        return level;
    }

    /**
     * Sets the level of the Sudoku puzzle.
     * 
     * @param level the level of this Sudoku game
     */
    public void setLevel(String level) {
        this.level = level;
    }

    /**
     * Retrieves the starting board of the Sudoku puzzle.
     * 
     * @return the starting board as a 2D array.
     */
    public int[][] getStartBoard() {
        return deepCopy(startBoard);
    }

    /**
     * Sets the starting board of the Sudoku puzzle by creating a deep copy of the
     * input parameter board.
     * 
     * @param startBoard 2D array of the starting Sudoku board
     */
    public void setStartBoard(int[][] startBoard) {
        this.startBoard = deepCopy(startBoard);
    }

    /**
     * Retrieves the current Sudoku board.
     * 
     * @return current Sudoku board as a 2D array.
     */
    public int[][] getCurrBoard() {
        return currBoard;
    }

    /**
     * Sets the current Sudoku board.
     * 
     * @param startBoard 2D array of the current Sudoku board
     */
    public void setCurrBoard(int[][] currBoard) {
        this.currBoard = deepCopy(currBoard);
    }

    /**
     * Retrieves the solved Sudoku board.
     * 
     * @return solved Sudoku board as a 2D array.
     */
    public int[][] getSolvedBoard() {
        return deepCopy(solvedBoard);
    }

    /**
     * Sets the solved Sudoku board.
     * 
     * @param solvedBoard 2D array of the solved Sudoku board
     */
    public void setSolvedBoard(int[][] solvedBoard) {
        this.solvedBoard = deepCopy(solvedBoard);
    }

    // ============================================ Methods

    /**
     * Creates a deep copy of a 2D array.
     * 
     * @param board the 2D array to copy
     * @return a deep copy of a 2D array
     */
    public int[][] deepCopy(int[][] board) {
        // making another 2D array to hold
        int[][] deepCopy = new int[board.length][];

        // looping through every "outer" array (which holds
        // another array)
        for (int i = 0; i < board.length; i++) {
            // using .clone() to make a deep copy since the ints
            // themselves are not objects
            deepCopy[i] = board[i].clone();

        }
        return deepCopy;
    }

    /**
     * Displays the current sudoku board made of a 2D array.
     * 
     * @param board the Sudoku board to display
     */
    @Override
    public void displayPuzzle(int[][] board) {
        // printing the column headers
        System.out.print("    ");
        for (int i = 0; i < board.length; i++) {
            System.out.print(i + "  ");
            if ((i + 1) % 3 == 0) {
                System.out.print("  ");
            }

        }
        // creating new line after header
        System.out.println();
        // printing top divider
        System.out.print("  " + "==================================");
        System.out.println();

        // Loop through every row (each element of the 2D array):
        for (int row = 0; row < board.length; row++) {
            // printing row labels
            System.out.print(row + " " + "| ");

            // Loop through every column in the current row:
            for (int col = 0; col < board[row].length; col++) {
                // Print every row,col value in the 2D array:
                // if the value isn't 0, print it
                if (board[row][col] != 0) {
                    System.out.print(board[row][col]);
                    System.out.print("  "); // space between numbers
                    // if it's a zero, print blank space
                } else {
                    System.out.print(" ");
                    System.out.print("  ");
                }
                if ((col + 1) % 3 == 0) {
                    System.out.print("| ");

                }
            }

            // creating a new line after each row to simulate the board
            System.out.println();
            // printing row dividers after rows 2 and 5
            if (row == 2 || row == 5) {
                System.out.println("  " + "|" + "================================" + "|");
            }
        }
        // printing bottom divider
        System.out.println("  " + "==================================");

    } // end displayPuzzle()

    /**
     * Checks whether the user's move was correct for the solved board.
     * 
     * @param r the row the move was in
     * @param c the column the move was in
     * @param val the value of the move
     * @return true if correct, false if not.
     */
    @Override
    public boolean checkMove(int r, int c, int val) {
        // retrieving the correct value for that row/column spot
        int[][] solved = this.getSolvedBoard();
        int answer = solved[r][c];
        // comparing to what the user put there, returning true for correct
        // and false for incorrect
        return answer == val;

    }

}
