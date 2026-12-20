import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * This is a Hero. The purpose of the Hero is to collect
 * messages and avoid vil
 * 
 * @author (Triron@email.sc.edu)
 * @version (10/22/26)
 */
public class Hero2 extends Actor
{
    /* FIELDS */
    private GreenfootImage image1;
    private GreenfootImage image2;
    private int messagesCollected;
    private int livesRemaining;
    private GameManager myGameManager;
    private GameState state;
    private boolean started = false;
    private int cycleCount;
    private int speed;

    /* CONSTRUCTOR */

    /**
     * Initializes a newly-instantiated Hero object
     */
    public Hero2(GameManager gm)//GameManager myGameManager)
    {
        myGameManager = gm;
        speed = 5;
        state = myGameManager.getState();
        livesRemaining = myGameManager.getLivesRemaining();
        image1 = new GreenfootImage("hero_front.png");
        image2 = new GreenfootImage("hero_side.png");
        this.myGameManager = myGameManager;
    } // end Hero constructor

    /**
     * Act - do whatever the Hero wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        if (myGameManager.getState() == GameState.PLAYING)
        {
            checkMessageCollected(myGameManager);
            move(speed);
            getLivesRemaining();
            cycleCount++;
            turnAtEdge();
            randomTurn();
            randomTurnTowardsCenter();
            if (cycleCount == 10)
            {
                switchImage();
                cycleCount = 0;
            } // end INNER if

            getMessagesCollected();
        } // end if
    }// end method act

    private void switchImage()
    {
        if (getImage() == image1)
        {
            setImage(image2);
        }
        else
        {
            setImage(image1);
        } // end if/else
    } // end method switchImage

    /**
     * Adapted from the WhiteCell world within the Bloodstream class
     * Check whether Hero is touching message
     * If so collect message
     */
    private void checkMessageCollected(GameManager myGameManager)
    { 
        if (isTouching(Message.class)) 
        {
            removeTouching(Message.class); // remove Messages if touching Hero class
            myGameManager.addMessage();
            Greenfoot.playSound("freesound_community-collectcoin-6075.mp3");

        } // end if
    } // end method checkMessageCollected

    public int getMessagesCollected()
    {
        return messagesCollected;
    } // end method getMessagesCollected

    public int getLivesRemaining()
    {
        if (isTouching(Villain.class)) 
        {
            removeTouching(Villain.class); // remove Villain  if touching WhiteCell
            myGameManager.removeLife();
            Greenfoot.playSound("audiopapkin-sound-design-elements-impact-sfx-ps-154-571504.mp3");
            
            //Subtracts a life from hero when villain touches hero
            // instead going to create a hero life counter. 
            // This life counter will persist between the stage
        } // end outer if

        return livesRemaining;
    } // end method getLivesRemaining

    private void randomTurn()
    {
        if (Greenfoot.getRandomNumber(100) < 10)
        {
            turn(Greenfoot.getRandomNumber(91)-45);
        } // end if
    } // end method randomTurn

    private void randomTurnTowardsCenter()
    {
        if (Greenfoot.getRandomNumber(100) < 1)
        {
            turnTowards(getWorld().getWidth() / 2, getWorld().getHeight() / 2);
        } // end if
    } // end method randomTurnTowardsCenter

    private void turnAtEdge()
    {
        if (isAtEdge())
        {
            turn(20);
        } // end if
    } // end method turnAtEdge
}