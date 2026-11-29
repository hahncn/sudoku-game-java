
/*
 * Name: Claudia Hahn
 * Class: CSE 271B
 * Date: Nov. 10th, 2026
 * Description: This interface is part of Project 3, which aims to make
 * a playable Sudoku minigame.
 */

/**
 * The Playable interface lists the behaviors of any playable game.
 */
public interface Playable {

    /**
     * Facilitates gameplay, prompts the user with rules, asks 
     * for a menu selection, etc.
     */
    void playGame();
    
    /**
     * Ends the current game and gives a summary of the user's performance.
     */
    void endGame();
    
    /**
     * Gives a hint to the user.
     */
    void giveHint();
    
    /**
     * Clears the current game board.
     */
    void reset();
}
