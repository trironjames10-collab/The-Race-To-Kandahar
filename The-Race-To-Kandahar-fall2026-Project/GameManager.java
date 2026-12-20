import greenfoot.*;
import java.util.List;
import greenfoot.UserInfo;

/**
 * Write a description of class GameManager here.
 * 
 * @author (Triron@email.sc.edu) 
 * @version (a version number or a date)
 */
public class GameManager  
{
    // instance variables - replace the example below with your own
    private int timeCounter;
    private int messagesCollected = 0;
    private GameState state;
    private boolean started;            // checks to see if the game has started ('true') or not ('false')
    private String scoreMessage;
    private boolean nfcFeaturesEnables; // Checks to see whether or not 
    private int livesRemaining;                         // Javamiibo's NFC tag was scanned
    private Hero myHero;
    private boolean nfcFeaturesEnabled;
    private int bestOverallTime;
    private GreenfootSound backgroundMusic;
    private GreenfootSound loseSound;
    private Hero2 myHero2;

    /**
     * Constructor for objects of class GameManager
     */
    public GameManager()
    {
        timeCounter = 0;
        messagesCollected = 0;
        state = GameState.PLAYING;
        started = false;
        bestOverallTime = -1;
        livesRemaining = 3;
        backgroundMusic = new GreenfootSound("leberch-epic-war-248014.mp3");
        loseSound = new GreenfootSound("universfield-sad-trumpet-278822.mp3");
        scoreMessage = "Saved scores have not been checked.";
    } // constructor GameManager

    /**
     * Allows the GameManager to keep track of the Hero's remaining lives between the 
     * Garden and Mosque worlds. Sets the GameManager's livesRemaining equal to the Hero
     * class lives remaining.
     */
    public void setLivesRemaining( int livesRemaining)
    {
        if (livesRemaining > 0 && !started && state == GameState.PLAYING)
        {
            this.livesRemaining = livesRemaining;
        }
    } // method setLivesRemaining

    /**
     * Increments the timeCounter by 1 whenever the gamestate = PLAYING.
     * 
     * Utilized in the Garden and Mosque worlds.
     */
    public void tick()
    {
        if (state == GameState.PLAYING)
        {
            started = true;
            timeCounter++;
        } // end if
    } // end method tick

    /**
     * Starts the background music
     * 
     * Utilized in the Garden and Mosque worlds.
     */
    public void startMusic()
    {
        if (state == GameState.PLAYING)
        {
            backgroundMusic.playLoop();
        } // end if
    } // method startMusic

    /**
     * Pauses the background music
     * 
     */
    public void pauseMusic()
    {
        backgroundMusic.pause();
    } // method pauseMusic

    /**
     * Stops the background music regardless of if the gamestate is won or loss.
     */
    public void stopAllSounds()
    {
        if (state == GameState.WON && backgroundMusic.isPlaying())
        {
            backgroundMusic.stop();
        }
        else if (state == GameState.LOST && backgroundMusic.isPlaying())
        {
            backgroundMusic.stop();
        } // end if/else
    } // end method stopAllSounds

    /**
     * keeps a record of the number of messages collected. Sets the 
     * GameState to WON if 15 messages have been collected in total between
     * the Garden and Mosque worlds.
     * 
     * Utilized in the Mosque and Garden worlds.
     */
    public void recordMessagesCollected()
    {
        if (state == GameState.PLAYING)   
        {
            messagesCollected++;
            if (messagesCollected >= 15)
            {
                state = GameState.WON;
            } // end inner if
        } // end outer if
    } // end method recordMessagesCollected

    /**
     * returns the amount of messages the Hero has collected
     */
    public int getMessagesCollected()
    {
        return messagesCollected;
    } // end method getMessagesCollected

    /**
     * adds a message to the GameManager message counter each time the Hero 
     * collects a message
     */
    public void addMessage()
    {
        messagesCollected++;
    } // end method addMessage

    /**
     * Sets the game state to LOST if the game state was currently playing
     */
    public void recordHeroDefeated()
    {
        if (state == GameState.PLAYING)
        {
            state = GameState.LOST;
        } // end if 
    } // end method recordHeroDefeated

    /**
     * Initializes the starting time for the timeCounter to ensure the counter
     * persists between both the Garden and Mosque worlds.
     */
    public void setStartingTime( int timeCounter )
    {
        if (timeCounter > 0 && !started && state == GameState.PLAYING)
        {   
            this.timeCounter = timeCounter;
        } // end if
    } // end method setCurrentTime 

    /**
     * returns the current time within the given world.
     */
    public int getCurrentTime()
    {
        return timeCounter;
    } // end method getTimeLeft

    /**
     * initializes the livesRemaining counter to ensure that the counter 
     * persists between the Garden and Mosque worlds.
     */
    public void setStartingLives(int livesRemaining)
    {
        if (livesRemaining > 0 && !started && state == GameState.PLAYING)
        {
            this.livesRemaining = livesRemaining; 
        } // end if
    } // end method setStartingLives

    /**
     * removes a life from the GameManager life counter each time the Hero 
     * looses a life through coming in contact with the Villain.
     */
    public void removeLife()
    {
        livesRemaining--;
    } // end method removeLife

    /**
     * returns the amount of lives the Hero has remaining
     */
    public int getLivesRemaining()
    {
        return livesRemaining;
    } // end method getLivesRemaining

    /**
     * A public "getter" (accessor) method to enable
     * access to the GameManager's nfcFeaturesEnabled flag (true or false)
     * 
     * @return true if the game's additional feature(s) are enabled by a detected NFC tag or card
     */
    public boolean isNfcFeaturesEnabled()
    {
        return nfcFeaturesEnabled;
    } // end method isNfcFeaturesEnabled

    /**
     * A public "setter" (mutator) method to enable modification 
     * of the private `nfcFeaturesEnabled` variable
     * 
     * @param nfcFeaturesEnabled true to enable NFC features, false otherwise
     */
    public void setNfcFeaturesEnabled( boolean nfcFeaturesEnabled )
    {
        this.nfcFeaturesEnabled = nfcFeaturesEnabled;
    } // end method setNfcFeaturesEnabled

    /**
     * Updates the best time only if the game is won and the winning time is faster than 
     * the previous best time. If there is not a previous saved score is then the new time 
     * is automatically faster than the saved time which is initialized to 0.
     */
    public void updateSavedTimes()
    {
        if (state != GameState.WON)
        {
            scoreMessage = "Time not saved: the game was not won.";
            return;
        } // end if

        if (!UserInfo.isStorageAvailable())
        {
            scoreMessage = "Score saving is unavailable.";
            return;
        } // end if

        UserInfo myInfo = UserInfo.getMyInfo();
        if (myInfo == null)
        {
            scoreMessage = "Not logged in: time not saved.";
            return;
        } // end if

        int newTime = getCurrentTime();
        int savedTime = myInfo.getScore();
        myInfo.store();

        /*List<UserInfo> highScores = UserInfo.getTop(1);
        if (highScores != null && highScores.size() > 0)
        {
        bestOverallTime = highScores.get(0).getScore();
        } // end if*/

        if (savedTime == 0 || newTime < savedTime)
        {
            myInfo.setScore(newTime);
            myInfo.store();
            bestOverallTime = newTime;
            scoreMessage = "New best time: " + newTime;
        }
        else
        {
            scoreMessage = "Your best time is still " + savedTime;
        } // end if/else

        /* 
         * This "guard condition" causes this method to generate a
         * message (to be displayed on the results screen) and exit early
         * if the game is lost (i.e., "not won")
         * (again, the `return` statement effectively results in 
         * skipping all of the remaining code in this method)
         */        

    } // end method updateSavedTimes

    /**
     * retrieves the best overall time.
     */
    public int getBestOverallTime()
    {
        return bestOverallTime; 
    } // end method getBestOverallTime

    /**
     * returns the scoreMessage
     */
    public String getScoreMessage()
    {
        return scoreMessage;
    } // end method getScoreMessage

    /**
     * sets the game state to LOST
     */
    public void setLost()
    {
        state = GameState.LOST;
    } // end method setLost

    /**
     * sets the game state to WON
     */
    public void setWon()
    {
        state = GameState.WON;
    } // end method setWon

    /**
     * sets the game state to PLAYING
     */
    public void setPlaying()
    {
        state = GameState.PLAYING;
    } // end method setPlaying

    /**
     * returns the game state
     */
    public GameState getState()
    {
        return state;
    } // end method getState

}
