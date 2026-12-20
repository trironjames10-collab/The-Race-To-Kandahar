import greenfoot.*;

/** 
 * Shows the finished game's result and allows the player to start again. 
 * 
 * A few notes about our architecture:
 * Clear responsibilities: shows the outcome, score/rating, and overall best,
 * requests saving, and offers restart; has the existing manager reference.
 * High cohesion: everything here supports the results screen.
 * Low coupling: gets results and requests saving through GameManager's public
 * methods, so it doesn't need to use UserInfo directly.
 * Separation of concerns: presents the result; leaves match rules and saved
 * score updates to GameManager. Restart creates a fresh CrabWorld.
 *
 * @author Triron@email.sc.edu
 * @version            
 */
public class EndWorld extends World
{
    /* FIELDS / INSTANCE VARIABLES */
    private GameManager myGameManager; // necessary for data persistence
    // from `CrabWorld` to `EndWorld`

    /* CONSTRUCTORS */
    /**
     * Initializes a newly-instantiated `EndWorld` object.
     * This constructor initializes the
     * object as part of creating it.
     * It doesn't keep running once per frame! (This
     * stands in contrast to the `act` method, which 
     * begins executing once the game is running, and 
     * executes once per "animation frame")
     */
    public EndWorld(GameManager myGameManager)
    {
        super(600, 600, 1);
        this.myGameManager = myGameManager; // this programming pattern is very common
        // in object-oriented programming; we'll
        // discuss this further when we formally
        // explore the topic of "encapsulation," but
        // what's happening here is that we 
        // are setting the value of the INSTANCE variable
        // `myGameManager` to be equal to the value of 
        // the corresponding (and identically-named) 
        // LOCAL variable `myGameManager`. The keyword
        // `this` is used to tell the compiler which 
        // of the two `myGameManager` variables is
        // the instance variable, as `this` functions
        // a "self-reference" to the current object
        // instantiated from this class.

        setBackground("end_world.png"); // not STRICTLY necessary if you used the image `sand.jpg`
        // when creating the `EndWorld` class in the first place;
        // I'm leaving this line of code here to illustrate
        // how you can programmatically update the background
        // image of the current World subclass object
        /*
         * This multi-way `if/else` statement effectively 
         * implements the logic of the `display outcome` responsibility
         * that was listed on our CRC card for the `EndWorld` class
         * (if you like, you could "factor this out" into a separate 
         * method, like `displayOutcome()`, but the logic is arguably
         * short enough to leave it here in the constructor.)
         */

        /*
         * This line of code effectively implements
         * the logic of the "requestSave" responsibility
         * that was listed on the CRC card for the `EndWorld` class
         */
        myGameManager.updateSavedTimes();

        /*
         * This statement effectively implements the logic of the 
         * "display final score" responsibility
         * that was listed on our CRC card for the `EndWorld` class
         */
        int score = myGameManager.getCurrentTime();
        String rating;

        /*
         * This example of a multi-way if/else statement that follows the 
         * usual guidance of making sure you test your MOST specific condition
         * first (with each `else if` clause testing progressively LESS
         * specific conditions). 
         * 
         * Why is this important here? Well, for example a score of 2500 also
         * satisfies score >= 1000, so checking that first would give us
         * "Good" instead of "Excellent". Once we encounter a condition
         * that evaluates to `true`, we execute the corresponding block
         * of code and exit the multi-way if/else statement.
         */
        if ( myGameManager.getCurrentTime() <= 1500)
        {
            rating = "Excellent";
        }
        else if (myGameManager.getCurrentTime() > 1700)
        {
            rating = "Good";
        }
        else 
        {
            rating = "Keep practicing";
        } // end multi-way if/else

        /*
         * We will ONLY display the rating if the game is `WON`:
         */
        String finalScoreMessage = "Final score: " + score;
        if ( myGameManager.getState() == GameState.WON ) {
            finalScoreMessage += " (" + rating + ")"; // uses the compound CONCATENATION assignment
            showText("You Win!", 290, 140);                                          // operator (which looks the same as the 
            // compound ADDITION assignment operator, +=)
            // to "append" the rating to the end
            // of `finalScoreMessage`
        } // end if
        else 
        {
            showText("You Lost!", 290, 140);
        } // end if/else
        //showText( "Game Result: " + myGameManager.getState(), 290, 140);
        showText(finalScoreMessage, 290, 210);

        /*
         * This `if/else` statement effectively 
         * implements the logic of the "display overall best score" responsibility
         * that was listed on our CRC card for the `EndWorld` class
         */
        if (myGameManager.getBestOverallTime() > 0)
        {
            showText("Best overall time: " + myGameManager.getBestOverallTime(), 290, 240);
        }
        else // otherwise, if the current best overall is -1, we show "unavailable" instead
        {
            showText("Best overall: unavailable", 280, 230);
        } // end if/else

        /*
         * Retrieves the `scoreMessage` String describing the score-storage
         * result. There may be no save attempt (for example, after a loss).
         * (for more details, see the `updateSavedScores` method in
         * the `GameManager` class)
         */
        showText(myGameManager.getScoreMessage(), 280, 270);

        /*
         * This is a placeholder for a possible message to 
         * display to help (explicitly) enable some form of
         * tangential learning. This is JUST a placeholder for
         * the purpose of having a tangential learning-related
         * user story to include in the demo Trello board --
         * I expect you to come up with something much more
         * interesting and creative!
         */
        showText("*** FUN FACT ***\nDuring the Mughal-Safavid War of 1649-1653 \nthere were 3 unsuccesfull attempts to retake Kandahar \nupon loosing control of the province in 1649!", 290, 330);        

        /*
         * This is simply the "prompt" to the user to let
         * them know what they need to do to reset the game
         * and play again. (The actual logic for checking for 
         * the "Enter" keypress is in the `act` method below.)
         */
        showText("Press Enter to play again", 280, 500);
    } // end EndWorld constructor

    /* METHODS */   
    /**
     * Specifies what occurs during each "frame" of gameplay
     * while this world is active. In this particular version,
     * we simply check for the "enter" key to be pressed, at 
     * which point we reset the game by loading a fresh new instance
     * of the original stage (`CrabWorld`). 
     * 
     * Note that in this case, the call to the CrabWorld constructor
     * (i.e., 'new CrabWorld()`) is NOT passing a reference to
     * the current `GameManager` object as an argument. This makes sense 
     * because we are "resetting" the match. The overloaded 1-arg constructor
     * already exists, but simply passing the old manager would keep its
     * WON or LOST state and send us right back here!
     * If we later want to keep selected data (like the NFC flag), we could
     * copy those values into a fresh GameManager. Reusing the old one would
     * require resetting its ma tch state, countdown, counters, AND started
     * flag. For now, a fresh manager gives us a fresh match.
     */
    public void act()
    {
        if (Greenfoot.isKeyDown("enter"))
        {
            Greenfoot.setWorld(new Garden()); 

        } // end if

        stopped();
    } // end method act

    public void started()
    {
        myGameManager.startMusic();
    } // end method started

    public void stopped()
    {
        myGameManager.pauseMusic();
    } // end method stopped

} // end class EndWorld

