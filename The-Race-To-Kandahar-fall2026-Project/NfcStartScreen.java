import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import javax.smartcardio.*; // required for Smart Card input/output ("I/O")
import java.util.List;

/**
 * This is the title screen for the "The Race to Kandahar" game. It allows the player to
 * launch the game by plugging in an ACR122U smart card reader and placing
 * a compatible NFC tag or card in contact with the reader. If the NFC tag is 
 * recognized, the instance variable `nfcFeaturesEnabled` will be set to `true` in the
 * `GameManager` object, which will be passed to an overloaded `Garden` 
 * constructor so that the data are persistent within the game itself.
 * 
 * @author Triron@email.sc.edu
 * @version 
 */
public class NfcStartScreen extends World
{
    /* FIELDS */
    private boolean nfcFeaturesEnabled;
    private boolean spaceBarPressed;
    private boolean started;
    private GameManager myGameManager; 
    private boolean terminalNotFoundMessageDisplayed;

    /* CONSTRUCTORS */
    /**
     * Constructor for objects of class NfcStartScreen.
     */
    public NfcStartScreen()
    {    
        super(560, 560, 1);
        nfcFeaturesEnabled = false;
        spaceBarPressed = false;
        started = false; // used in conjunction with `start` method
        myGameManager = new GameManager();

        // Calling methods here is OK when the objects/data they need are ready.
        // showText can use this World after super(...) has initialized it.
        // Our GameManager also already exists, so calling its setter here
        // would be OK too! It isn't about which class a method belongs to.
        // (NOTE: The concatenated strings have been adjusted so that the
        //        text will fit within the 560x560 view on both PC and Mac)
        /*showText("Press the Run button, then plug in your NFC\n" 
            + "tag reader and try reading an NFC tag.\n\n" // note extra `\n` for blank line
            + "Or, if not using a smart card reader: press Run,\n" 
            + " and then press the space bar to start the game.\n\n"
            + "To fully reset the scenario, unplug the card reader,\n"
            + "close Greenfoot entirely, then restart the scenario.\n\n"
            + "Also: before uploading your scenario to the\n"
            + "Greenfoot website, set `Garden` as the World\n"
            + "subclass to be instantiated when the\n"
            + "scenario is loaded. If you don't do this, the\n" 
            + "Greenfoot server won't be able to \"transpile\" your\n" // note \" used to print literal double quote mark
            + "scenario to JavaScript, and the game won't run.", getWidth() / 2, getHeight() / 2 );*/
    } // end no-arg NfcStartScreen constructor

    /* METHODS */
    /**
     * Special note: this `act` method is designed to require the game
     * to be running (started) before the smart card reader can be checked
     */
    public void act() 
    {
        // call the `start` method only once
        if ( !started ) 
        {
            start();
        } // end if

        // Check the keyboard FIRST, before doing anything with the reader.
        // This also lets us do the class demo without any NFC equipment!
        if ( Greenfoot.isKeyDown("space") )
        {
            spaceBarPressed = true;
        } // end if

        if ( nfcFeaturesEnabled || spaceBarPressed )
        {
            Greenfoot.setWorld( new Garden( myGameManager ) ); // this enables GameManager and its data
            // to persist from one world to the next
            // (by analogy, this would be like a relay 
            // racer handing off a baton to the next racer)
            return; // We've started the game, so skip the reader check.
        } // end if

        checkForNfcConnection(); // No input yet? Check once, then try again durig the next `act()` cycle.
    } // end method act

    /**
     * This is our own one-time setup method, called on the first act().
     * It doesn't magically guarantee that ALL objects have been initialized!
     * We still need to make sure each object we use actually exists.
     * Here, myGameManager was already constructed above, so its setter
     * could also safely be called from the constructor. This start() method
     * just groups the setup that we've chosen to do on the first act().
     */
    private void start()
    {
        // myGameManager is ready because our constructor created it above.                
        myGameManager.setNfcFeaturesEnabled( nfcFeaturesEnabled ); // or we could pass `false` directly

        // after calling all "onetime" methods, flip the value
        // of `started` to `true` so that the start method won't be 
        // called again
        started = true;
    } // end method start

    /**
     * This method checks for a connected NFC smart card reader
     * and, if a reader is found, checks whether a tag/card is present NOW.
     * No card? Return and try again on another act(), rather than waiting here.
     * A successful read doesn't require the player to remove the card.
     */
    public void checkForNfcConnection() {
        /*
         * TODO: Test this with a real NFC reader (e.g., the ACR122U) and tag!
         * Check that an empty reader leaves Space responsive, a successful
         * scan starts the game without removing the tag, and the SAME manager
         * carries nfcFeaturesEnabled = true into CrabWorld.
         * The indefinite waits are gone, but connect/transmit can still take
         * some time depending on the actual reader and its driver.
         *
         * NOTE: When we work with file I/O (input/output) in CSCI/ISAT B146, we will 
         * find that exception handling is required because many unexpected situations
         * can arise (missing files, incorrect permissions, etc.). Similarly, when you
         * use Java to connect to resources such as networks, databases, and devices,
         * you should (and may be required to use) exception handling to keep your
         * program running (i.e., in a "fail-safe" state) when resources are missing,
         * when connections fail, etc.
         * 
         * For more information about exception handling in Java, see:
         * https://docs.oracle.com/javase/tutorial/essential/exceptions/index.html
         * 
         * For more information about the Java's SmartCardIO package (javax.smartcardio), see:
         * https://docs.oracle.com/en/java/javase/17/docs/api/java.smartcardio/javax/smartcardio/package-summary.html
         */
        try {
            TerminalFactory factory = TerminalFactory.getDefault();
            List<CardTerminal> terminals = factory.terminals().list(); // requires `import java.util.List` above

            if (!terminalNotFoundMessageDisplayed && terminals.isEmpty()) 
            {
                System.out.println("No terminals found. Try plugging in a smart card reader.");
                terminalNotFoundMessageDisplayed = true;
            } 
            else if ( !terminals.isEmpty() )
            {
                CardTerminal terminal = terminals.get(0); // if multiple terminals found, get the 1st terminal (i.e., at index 0)

                if ( !terminal.isCardPresent() )
                {
                    return; // Don't wait! The next act() checks Space first again.
                } // end if

                System.out.println("Using terminal: " + terminal.getName());

                Card card = terminal.connect("*"); // Connect to the card

                CardChannel channel = card.getBasicChannel(); // gets logical connection channel to card

                // APDU = Application Protocol Data Unit
                // This is the main unit of communication between the smart card 
                // and the smart card reader
                CommandAPDU command = new CommandAPDU(new byte[]{(byte) 0xFF, (byte) 0xCA, 0x00, 0x00, 0x00}); // Get Data APDU: request the card's UID
                ResponseAPDU response = channel.transmit(command);

                if (response.getSW1() == 0x90 && response.getSW2() == 0x00) { // SW = "status word"
                    byte[] data = response.getData();
                    System.out.print("Card UID: ");
                    for (byte b : data) {
                        System.out.printf("%02X ", b);
                    } // end for

                    System.out.println(); // advances to next line of debug output

                    nfcFeaturesEnabled = true; // when this is set to `true`, the next call to the `act` method
                    // will no longer call this checkForNfcConnection() method

                    myGameManager.setNfcFeaturesEnabled( nfcFeaturesEnabled ); // this ensures that `nfcFeaturesEnabled` is also
                    // set in our GameManager object referenced by `myGameManager`
                    // (we could also pass the argument `true` directly)
                } else {
                    System.out.println("Error reading card UID.");
                } // end if/else

                card.disconnect(false); // Disconnect from the card
                // No wait for removal: the next act() can start CrabWorld.
            } // end if/else
        } 
        catch (CardException e) 
        {        
            // Some setups report "list() failed" when the reader/service isn't
            // available. That message isn't guaranteed: no reader can also just
            // produce an empty list (handled above). Here we suppress exceptions
            // containing that text and display other CardException messages.
            if ( !e.getMessage().contains("list() failed") ) 
            {
                System.err.println("The card was not read. Please try again. Error = " + e.getMessage());
            } // end if

        } // end try statement

    } // end method checkForNfcConnection
    
    public boolean isNfcFeaturesEnabled()
    {
        return nfcFeaturesEnabled;
    }
} // end class NfcStartScreen
