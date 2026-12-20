import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * This is a Hero. The purpose of the Hero is to collect
 * messages and avoid vil
 * 
 * @author (Triron@email.sc.edu)
 * @version (10/22/26)
 */
public class Hero extends Actor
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

    /* CONSTRUCTOR */

    /**
     * Initializes a newly-instantiated Hero object
     */
    public Hero(GameManager gm)//GameManager myGameManager)
    {
        myGameManager = gm;
        state = myGameManager.getState();
        livesRemaining = myGameManager.getLivesRemaining();
        image1 = new GreenfootImage("hero_front.png");
        image2 = new GreenfootImage("hero_side.png");
        this.myGameManager = myGameManager;
    } // end Hero constructor

    /* METHODS */
    /**
     * Act - do whatever the Hero wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        if (myGameManager.getState() == GameState.PLAYING)
        {
            checkKeyPress();
            checkMessageCollected(myGameManager);
            getLivesRemaining();
            cycleCount++;
            if (cycleCount == 10)
            {
                switchImage();
                cycleCount = 0;
            } // end INNER if

            getMessagesCollected();
            changeWorld();
        } // end if
    }// end method act

    /**
     * Switches between two seperate images of the hero to depict character animation.
     */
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
     * Check whether a keyboard key has been pressed and react if it has.
     */
    private void checkKeyPress()
    {
        if (Greenfoot.isKeyDown("up")) 
        {
            setLocation(getX(), getY()-7);
        } // end if
        if (Greenfoot.isKeyDown("down")) 
        {
            setLocation(getX(), getY()+7);
        } // end if
        if ( Greenfoot.isKeyDown("left") )
        {
            setLocation(getX()-7, getY());
        } // end if
        if (Greenfoot.isKeyDown("right") )
        { 
            setLocation(getX()+7, getY());
        } // end if
    } // end method checkKeyPress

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

        if (isTouching(Door.class))
        {
            if(myGameManager.getMessagesCollected() >= 5)
            {
                Greenfoot.setWorld( new Mosque(myGameManager) );
                return;

            }  // end inner if
        } // end outer if

    }// end method checkMessageCollected

    /**
     * returns the amount of messages that have been collected
     */
    public int getMessagesCollected()
    {
        return messagesCollected;
    } // end method getMessagesCollected

    /**
     * gets the lives remaining directly from the hero class and then passes the life lost
     * value through the removeLife method of the gamemanager. That way life count is being 
     * tracked both by the Hero and the GameManager classes.
     */public int getLivesRemaining()
    {
        if (isTouching(Villain.class)) 
        {
            removeTouching(Villain.class); // remove Villain  if touching WhiteCell
            myGameManager.removeLife();
            Greenfoot.playSound("audiopapkin-sound-design-elements-impact-sfx-ps-154-571504.mp3");
            if (livesRemaining <= 0)
            {
                myGameManager.setLost();
                // stops the game if the hero has 0 lives or less
            } // end inner if
            //Subtracts a life from hero when villain touches hero
            // instead going to create a hero life counter. 
            // This life counter will persist between the stage
        } // end outer if

        return livesRemaining;
    } // end method getLivesRemaining

    /**
     * Changes worlds depending on which door the Hero is touching.
     * Conditions must be met to move on to the next level/world.
     * To move on to the Mosque world, must collect 5 messages from the Garden world.
     * To move on to the EndWorld, must collect 10 messages from the Mosque world and 15
     * or 15 messages total between the 2 worlds.
     * 
     * Utilized in both the Garden and Mosque worlds.
     */
    public void changeWorld()
    {
        if(isTouching(Door.class))
        {
            if (messagesCollected >= 5)
            {
                Greenfoot.setWorld(new Mosque(myGameManager)); 
            } // end inner if
        } // end if

        if(isTouching(Door2.class))
        {
            if (myGameManager.getMessagesCollected() >= 15)
            {
                myGameManager.setWon();
                Greenfoot.setWorld(new EndWorld(myGameManager));  
            } // end inner if
        } // end if 
    } // end method changeWorld
} // end Hero class