import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * A Villain wanders around the Garden and Mosque and captures and defeates Hero's
 * 
 * A few notes about how this class follows good software architecture practices:
 * 
 * 1) Clear responsibilities: handles wandering, appearance, and defeating the hero;
 *     has front and side image and a Gamemanager reference.
 * 2) High cohesion: its methods all work together to control this actor.
 * 3) Low coupling: searches for the Hero without having a reference to the Hero class.
 * 4) Seperation of concerns: reports when it defeats a hero; leaves deciding the outcome 
 *    and what further actions will be taken next to other classes.
 * 
 * @author (Triron@email.sc.edu) 
 * @version (a version number or a date)
 */
public class Villain extends Actor
{
    /* FIELDS */
    private int speed;
    private GameManager myGameManager;
    private GreenfootImage image1;
    private GreenfootImage image2;
    private int cycleCount;

    /* CONSTRUCTOR */
    public Villain(GameManager myGameManager)
    {
        speed = 4;
        this.myGameManager = myGameManager;
        image1 = new GreenfootImage("villain_front.png");
        image2 = new GreenfootImage("villain_side.png");
    } // end Villain constructor

    /* METHODS */
    /**
     * Specifies what the Villain does during each "frame" of gameplay
     * while this world is active
     */
    public void act()
    {
        if (myGameManager.getState() == GameState.PLAYING)
        {
            turnAtEdge();
            randomTurn();
            randomTurnTowardsCenter();
            move(speed);
            cycleCount++;
            if (cycleCount == 10)
            {
                switchImage();
                cycleCount = 0;
            } // end INNER if
        } // end OUTER if
    } // end method act

    /**
     * Switch between Villain image1 and image 2.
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
     * Turn the Villain by up to 45 degrees, ten percent of the time. 
     */
    private void randomTurn()
    {
        if (Greenfoot.getRandomNumber(100) < 10)
        {
            turn(Greenfoot.getRandomNumber(91)-45);
        } // end if
    } // end method randomTurn

    /**
     * Causes the Villain to infrequently turn towards the center 
     * of the screen.
     */
    private void randomTurnTowardsCenter()
    {
        if (Greenfoot.getRandomNumber(100) < 1)
        {
            turnTowards(getWorld().getWidth() / 2, getWorld().getHeight() / 2);
        } // end if
    } // end method randomTurnTowardsCenter

    /**
     * Causes the Villain to turn by a numerical amount       
     * if it is in contact with the edge of the screen.
     */
    private void turnAtEdge()
    {
        if (isAtEdge())
        {
            turn(20);
        } // end if
    } // end method turnAtEdge
} // end clas Villain
