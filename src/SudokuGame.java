/*
 * Name: Claudia Hahn
 * Class: CSE 271B
 * Date: November 10th, 2026
 * This program is part of Project 3, which aims to create a playable Sudoku game.
 */

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * The SudokuGame class represents a single game of Sudoku, and has an instance
 * property called puzzle of the type Sudoku. This class also implements the
 * interface Playable.
 */
public class SudokuGame implements Playable {

    // ========================================== Instance Properties
    private Sudoku puzzle;

    // ========================================== Constructor

    /**
     * Workhorse constructor that initializes all SudokuGame instance properties.
     * 
     * @param puzzle the Sudoku puzzle being done
     */
    public SudokuGame(Sudoku puzzle) {
        this.setPuzzle(puzzle);

    }

    // =========================================== Getters & Setters
    /**
     * Retrieves the puzzle used in this SudokuGame.
     * 
     * @return puzzle Sudoku object
     */
    public Sudoku getPuzzle() {
        return puzzle;
    }

    /**
     * Sets the puzzle being used in this SudokuGame.
     * 
     * @param puzzle the puzzle to be set
     */
    public void setPuzzle(Sudoku puzzle) {
        this.puzzle = puzzle;
    }

    /**
     * Generalized version of the getRow() method. Takes in a keyboard Scanner, and
     * a specification which row or column is to be edited, and what value to insert
     * 
     * @param kb     Scanner reading from the keyboard
     * @param rowCol String to indicate what the user wants to do. "row" to edit a
     *               row, "column" to edit a column, or "value" to insert a value.
     * @return int of the row/column the user would like to edit
     */
    public int getInput(Scanner kb, String rowCol) {
        // must say whether you would like a row or a column edited, or a value added
        // so rowCol should be "row", "column", or "value"
        String prompt = "edit";
        int min = 0;
        int max = 8;
        // if it's a value they want to insert, change the min and max
        if (rowCol.equals("value")) {
            prompt = "insert";
            min = 1;
            max = 9;
        }

        int row = -1;
        // looping until valid input
        while (row == -1) {
            System.out.println();
            System.out.print("Please enter the " + rowCol + " you would like to " + prompt + ": ");
            try {
                // input must be an int between 0 and 8 for choosing row/col
                // and 1 and 9 for inserting a value
                int num = kb.nextInt();
                kb.nextLine();
                if (num >= min && num <= max) {
                    row = num;
                } else {
                    throw new IllegalArgumentException();
                }
            } catch (InputMismatchException ime) {
                System.out.println("Invalid. Enter an integer between " + min + " and " + max);
                kb.nextLine(); // clear Scanner

            } catch (IllegalArgumentException iae) {
                System.out.println("Invalid. Enter an integer between " + min + " and " + max);

            }

        }
        return row;
    }

    /**
     * Non-generalized version of getRow(). Takes in a Scanner and returns the value
     * of the row the user would like to edit as an int.
     * 
     * @param kb Scanner that reads from the keyboard
     * @return int describing the row the user would like to edit
     */
    public int getRow(Scanner kb) {
        // calls getInput() and defaults to "row"
        return getInput(kb, "row");
    }

    /**
     * Welcomes the user to the game and executes an action item.
     */
    @Override
    public void playGame() {

        System.out.printf("Welcome! Let's Play Sudoku, Level: %s\n", this.getPuzzle().getLevel());
        System.out.println();
        // loops until the user doesn't want to play anymore
        Scanner keyb = new Scanner(System.in);
        boolean playing = true;
        while (playing) {
            // displaying the current board
            this.getPuzzle().displayPuzzle(this.getPuzzle().getCurrBoard());

            // determine what the user wants to do:
            int userChoice = getMenuChoice(keyb);

            // executing user choice:
            if (userChoice == 1) {
                fillCell(keyb);
            } else if (userChoice == 2) {
                giveHint();

            } else if (userChoice == 3) {
                System.out.println();
                System.out.println("Showing original board:");
                System.out.println();
                this.getPuzzle().displayPuzzle(this.getPuzzle().getStartBoard());
                System.out.println();
                System.out.println("Current board: ");
                System.out.println();
            } else if (userChoice == 4) {
                boolean confirmed = confirm(keyb);
                if (confirmed) {
                    reset();
                } else {
                    System.out.println("Reset canceled.");
                    System.out.println();
                }

            } else if (userChoice == 5) {
                endGame();
                playing = false;
            }

        }
        keyb.close();

    }

    /**
     * Ends the current game of Sudoku and prints a confirmation message with game
     * stats (number of mistakes, percent of cells completed, and the solved board).
     */
    @Override
    public void endGame() {
        // counting the filled cells:
        int fillCount = 0;
        // looping through every row
        for (int row = 0; row < this.getPuzzle().getCurrBoard().length; row++) {
            // Loop through every column in the current row:
            for (int col = 0; col < this.getPuzzle().getCurrBoard()[row].length; col++) {
                // if the value isn't a 0, count it
                if (this.getPuzzle().getCurrBoard()[row][col] != 0) {
                    fillCount++;
                }
            }

        }
        double percent = fillCount * 100.0 / 81;
        // printing final message and displaying solved sudoku board
        System.out.println();
        System.out.printf("Game over. %d mistakes. %.0f%% completed. Solution:\n", this.getPuzzle().getMistakes(),
                percent);
        System.out.println();
        this.getPuzzle().displayPuzzle(this.getPuzzle().getSolvedBoard());

    }

    /**
     * Fills in a cell as a hint to the user. This is the first cell the program
     * finds when looping through.
     */
    @Override
    public void giveHint() {
        System.out.println();
        int[][] board = this.getPuzzle().getCurrBoard();
        int[][] solved = this.getPuzzle().getSolvedBoard();

        // loop through every row and column and fill in the first that
        // is a zero.
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col] == 0) {
                    board[row][col] = solved[row][col];

                    System.out.printf("Hint: filled in row %d, column %d with %d\n", row, col, solved[row][col]);
                    System.out.println();
                    return;
                }

            }
        }
        // if the board is already completed, don't fill anything in
        // only runs when there are no zeroes on the board
        System.out.println("The board is already complete.");
        System.out.println();

    }

    /**
     * Resets the sudoku board to the starting board and prints a confirmation
     * message.
     */
    @Override
    public void reset() {
        // setting the current board to a deep copy of the starting board
        // setCurrBoard() already deep copies, but doing it again here for clarity
        this.getPuzzle().setCurrBoard(this.getPuzzle().deepCopy(this.getPuzzle().getStartBoard()));

        System.out.println("The board has been reset.");
        System.out.println();

    }

    // Extra methods

    /**
     * Gets the user's choice from a menu of action items.
     * 
     * @param kb Scanner reading from keyboard
     * @return number of user's menu choice as an int
     */
    public int getMenuChoice(Scanner kb) {
        // loops until return
        while (true) {

            System.out.println();
            System.out.println("1. Write number");
            System.out.println("2. Get hint");
            System.out.println("3. Show original board");
            System.out.println("4. Clear board");
            System.out.println("5. Quit game and view solution");
            System.out.print("Enter choice: ");

            try {
                // collects user input and returns if it's valid
                int choice = kb.nextInt();
                kb.nextLine(); // consuming rest of line so confirm() works
                if (choice >= 1 && choice <= 5) {
                    return choice;
                } else {
                    System.out.println("Invalid. Enter an integer between 1 and 5.");
                }
            } catch (InputMismatchException ime) {
                System.out.println("Invalid. Enter an integer between 1 and 5.");
                kb.nextLine();

            }
        }
    }

    /**
     * Allows the user to fill in a cell of their choice on the Sudoku board. User
     * must specify the row, column, and value they wish to use.
     * 
     * @param kb Scanner to read from keyboard
     */
    public void fillCell(Scanner kb) {
        // getting row and column number
        int row = this.getInput(kb, "row");
        int col = this.getInput(kb, "column");

        int[][] board = this.getPuzzle().getCurrBoard();

        // user shouldn't be able to overwrite a filled cell -- return to menu
        if (board[row][col] != 0) {
            System.out.println();
            System.out.println("Cell is already filled. Please choose another action.");
            System.out.println();
            return;
        }
        // getting desired value and checking correctness
        int val = this.getInput(kb, "value");
        if (this.getPuzzle().checkMove(row, col, val)) {
            board[row][col] = val;
            System.out.println("Correct! Good work.");

        } else {
            // increment mistakes property if guess is wrong
            this.getPuzzle().setMistakes(this.getPuzzle().getMistakes() + 1);
            System.out.println();
            System.out.println("Incorrect. Please choose another action.");
            System.out.println();
        }
    }

    /**
     * Gets user confirmation about a decision (used for resetting the board).
     * 
     * @param kb Scanner to read from keyboard
     * @return true if user wants to proceed, false if not.
     */
    public boolean confirm(Scanner kb) {
        boolean asking = true;
        boolean choice = true;
        // get confirmation and loop until a valid response is given
        while (asking) {
            System.out.println();
            System.out.print("Are you sure? (Yes/No): ");

            String response = kb.nextLine();
            System.out.println();

            if (response.equalsIgnoreCase("yes")) {
                asking = false;
                choice = true;

            } else if (response.equalsIgnoreCase("no")) {
                asking = false;
                choice = false;
            } else {
                System.out.println("Invalid. Please enter Yes or No.");
            }
        }
        return choice;

    }

}
