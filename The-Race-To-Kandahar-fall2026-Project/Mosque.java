import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * 
 * @author (Triron@email.sc.edu) 
 * @version (a version number or a date)
 */
public class Mosque extends World
{
    /* FIELDS */
    private GameManager myGameManager; // Mosque "has-a" GameManager reference
    private Hero myHero; //Mosque "has-a" Hero reference
    private int time;     
    private int lives;
    private int frames = 0;

    /* CONSTRUCTORS */
    /**
     * Constructor that creates a new GameManager for the world.
     */
    public Mosque()
    {
        this(new GameManager());
    } // end constructor Mosque

    /**
     * Constructor that references to the game manager.
     */
    public Mosque(GameManager gm)
    {
        super(600, 600, 1); 
        myGameManager = gm;
        time = myGameManager.getCurrentTime();
        lives = myGameManager.getLivesRemaining();
        myHero = new Hero(myGameManager);
        prepare();
        showStatus();

    }  // end constructor mosque gamemanager

    /* METHODS */
    /**
     * Specifies what happens during each "frame" 
     * while the Mosque world is active
     * Adapted from little-crab-enhanced-fall2026-withNFC
     */
    public void act()
    {
        myGameManager.tick();
        if (myGameManager.getState() == GameState.PLAYING)
        {
            showStatus();
        } // end if

        if (myGameManager.getLivesRemaining() <= 0)
        {
            Greenfoot.setWorld( new EndWorld( myGameManager));
        } // end if

    } // end method act

    /**
     * References to the gamemanager to the current game manager
     */
    public GameManager getReferenceToCurrentGameManager()
    {
        return myGameManager;
    } // end method getReferenceToCurrentGameManager

    /**
     * Prepares all of the actor objects and messages that will appear
     * within the Mosque world.
     */
    private void prepare()
    {
        addObject ( myHero, 250, 200);

        for (int wormIndex = 0; wormIndex < 10; wormIndex++)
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
        Villain villain4 = new Villain(myGameManager);
        addObject(villain4, 481, 481);
        Villain villain5 = new Villain(myGameManager);
        addObject(villain5, 79, 270);

        Door2 door = new Door2();
        addObject(door, 300, 162);

        showStatus();
    } // end method prepare

    /**
     * Displays the timeLeft, messages collected, lives remaining, and another message 
     * within the Mosque world
     */
    private void showStatus()
    {
        showText("TimeLeft: " + myGameManager.getCurrentTime(), 280, 15);
        showText("Messages Collected: " + myGameManager.getMessagesCollected(), 280, 40);
        showText("Lives Remaining: " + myGameManager.getLivesRemaining(), 280, 65);
        showText("Collect 15 messages, then reach the castle gate", 280, 540);

    } // end method showStatus

} // end class Mosque

