
/*
 * Name: Claudia Hahn
 * Class: CSE 271B
 * Date: November 10th, 2026
 * This program is part of Project 3, which aims to create a playable
 * sudoku minigame.
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * The SudokuDriver class is where the gameplay for Project 3 occurs. This class
 * makes use of Sudoku, SudokuGame, Puzzle, and Playable.
 */
public class SudokuDriver {
    public static void main(String[] args) {

        // getting random textfile to use, loading boards,
        // creating Sudoku and SudokuGame objects
        SudokuGame s = createGame();
        // beginning the gameplay!
        s.playGame();

    }

    /**
     * Loads a 2D array with values from a Sudoku textfile.
     * 
     * @param fileName the name of the file to be read
     * @return 2D integer array containing Sudoku values
     */
    public static int[][] loadBoard(String fileName) {
        int[][] arr = new int[9][9];
        Scanner reader = null;
        try {
            reader = new Scanner(new File(fileName));
            int row = 0;

            while (reader.hasNextLine() && row < 9) {
                // splitting line into values
                String line = reader.nextLine();
                String parts[] = line.split(",");

                // populating the array values
                for (int col = 0; col < parts.length; col++) {
                    arr[row][col] = Integer.parseInt(parts[col]);
                }
                // incrementing row for next loop
                row++;
            }

        } catch (FileNotFoundException fnf) {
            System.out.println("File could not be found: " + fileName);

        } finally {
            if (reader != null) {
                reader.close();
            }

        }
        return arr;

    }

    /**
     * Loads 2D arrays based on a randomly chosen sudoku textfile for the game, then
     * assigns a level and creates the Sudoku and SudokuGame objects, returns
     * SudokuGame object to main for gameplay.
     * 
     * @return SudokuGame object
     */
    public static SudokuGame createGame() {
        // getting a random number between 1 and 5 (from the files)
        int num = (int) (Math.random() * 5) + 1;

        // loading board based on name of randomly chosen textfile.
        int[][] start = loadBoard("sudoku" + num + ".txt");
        int[][] solved = loadBoard("sudoku" + num + "Solved.txt");

        String level = "";
        if (num >= 1 && num <= 2) {
            level = "Easy";
        } else if (num > 2 && num <= 4) {
            level = "Medium";
        } else {
            level = "Hard";
        }

        // creating Sudoku object with the two boards and the level
        Sudoku puzzle = new Sudoku("Sudoku", 0, level, start, solved);

        // creating and returning SudokuGame object to play
        return new SudokuGame(puzzle);
    }

}
