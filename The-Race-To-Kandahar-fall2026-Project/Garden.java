import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Garden here.
 * 
 * @author (Triron@email.sc.edu) 
 * @version (a version number or a date)
 */
public class Garden extends World
{
    /* FIELDS */
    private GameManager myGameManager; // Garden "has-a" GameManager reference
    private Hero myHero; // Garden "has-a" Hero reference
    private Hero2 myHero2; // Garden "has-a" Hero reference

    /* CONSTRUCTORS */
    public Garden()
    {
        this(new GameManager());
    } // end constructor Garden

    public Garden(GameManager myGameManager)
    {
        super(600, 600, 1); 
        setBackground("Garden.png"); 
        this.myGameManager = myGameManager;
        
        myGameManager.setStartingTime(0);
        myGameManager.setLivesRemaining(3);
        prepare();
        
        if (myGameManager.isNfcFeaturesEnabled())
        {
            myGameManager.setStartingLives(5);
            myHero2 = new Hero2(myGameManager);
            addObject ( myHero2, 250, 400);
        }
        
        showStatus(); 
    } // end no-arg CrabWorld constructor

    /* METHODS */
    /**
     * Specifies what happens during each "frame" 
     * while the Garden world is active
     * Adapted from little-crab-enhanced-fall2026-withNFC
     */
    public void act()
    {
        myGameManager.tick();

        if (myGameManager.getState() == GameState.PLAYING)
        {
            showStatus();

            if (myGameManager.getLivesRemaining() <= 0)
            {
                Greenfoot.setWorld( new EndWorld(myGameManager) );
                stopped();
            } // end inner if
        } // end outer if

    } // end method act

    /**
     * This method prepares the Garden world with all of the objects that need 
     * to be placed in the world.  
     */
    private void prepare()
    {
        setBackground("Garden.png"); 

        myHero = new Hero(myGameManager);
        addObject ( myHero, 250, 400);

        for (int wormIndex = 0; wormIndex < 5; wormIndex++)
        {
            addObject(new Message(), 
                Greenfoot.getRandomNumber(531) + 15,
                Greenfoot.getRandomNumber(451) + 80);
        } // end for

        Villain villain = new Villain(myGameManager);
        addObject(villain, 334, 65);
        Villain villain2 = new Villain(myGameManager);
        addObject(villain2, 481, 481);
        Villain villain3 = new Villain(myGameManager);
        addObject(villain3, 79, 270);

        Door door = new Door(myGameManager);
        addObject(door, 300, 85);

    } // end method prepare

    /**
     * This method displays the time left, Hero state, lives remaining, 
     * and a message at the bottom of the screen.
     */private void showStatus()
    {
        showText("TimeLeft: " + myGameManager.getCurrentTime(), 280, 15);
        showText("Hero: " + myGameManager.getState() + "  Messages Collected: " + myGameManager.getMessagesCollected(), 280, 40);
        showText("Lives Remaining: " + myGameManager.getLivesRemaining(), 280, 65);
        showText("Collect 5 messages, then reach the EndWorld", 280, 540);

    } // end method showStatus

    /**
     * Starts the background music.
     */
    public void started()
    {
        myGameManager.startMusic();
    } // end method started

    /**
     * Pauses the background music.
     */public void stopped()
    {
        myGameManager.pauseMusic();
    } // end method stopped 
} // end class Garden   
