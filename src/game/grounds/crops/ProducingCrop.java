package game.grounds.crops;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Location;

import game.capabilities.Ability;
import game.grounds.liquids.Liquid;

import java.util.ArrayList;
import java.util.List;

/**
 * Class which represents a Crop that
 * can produce things.
 *
 * @author Louis Katsos
 * @author Anthony Wilson
 */
public abstract class ProducingCrop extends Crop {
    
    /**
     * The time it takes for this crop to produce things
     */
    private final int PRODUCE_TIME;
    
    /**
     * The time left until this crop produces
     */
    private int produceTimer;

    /**
     * The set of liquids this crop can accept for nourishment
     */
    private final List<Liquid> acceptableLiquids = new ArrayList<>();

    /**
     * Constructor for a ProducingCrop.
     * It assigns a name and display character,
     * adds capabilities, adds acceptable liquids,
     * and sets up the timer.
     * 
     * @param DisplayChar the character which will represent the Crop in the display
     * @param name the name of the crop
     * @param produceTime the time it takes (number of game ticks) to produce something
     * @param acceptableLiquids a list of liquids that can be used to nourish this crop
     */
    public ProducingCrop(char DisplayChar, String name, int produceTime, List<Liquid> acceptableLiquids) {
        super(DisplayChar, name);
        
        // Make the crop waterable
        this.addCapability(Ability.WATERABLE);
        
        // Add nourishing liquids
        for (Liquid liq : acceptableLiquids){
            this.acceptableLiquids.add(liq);
        }
        
        // Set up the production timer
        this.PRODUCE_TIME = produceTime;
        this.produceTimer = produceTime;
    }
    
    /**
     * Cause the crop to produce something.
     * Stored nourishment (liquids) are consumed (destroyed),
     * and the timer is reset.
     * 
     * @param location The location to place the produce
     * @return a message informing the user that the crop produced
     */
    public String produce(Location location){
        // Consume the liquids stored in this crop
        List<Liquid> CurrentLiquids = this.findCapabilitiesByType(Liquid.class);
        for (Liquid removedLiquid : CurrentLiquids) {
            this.removeCapability(removedLiquid);
        }
        
        //Reset timer
        produceTimer = PRODUCE_TIME;
        
        return this + " has produced.";
    }
    
    /**
     * Apply the progression of time to this crop.
     * If the timer has reached zero, produce things,
     * and otherwise reduce the timer if the crop is nourished.
     * 
     * @param location {@inheritDoc}
     */
    @Override
    public void tick(Location location) {
        // Produce if the timer reaches 0
        if (produceTimer == 0) {
            String message = produce(location);
            
            // Print the message to the user so that they know what happened
            Display display = new Display();
            display.println(message);
        }
        
        if (produceTimer != 0) {
            //Check if the plant has liquids that allow growth
            List<Liquid> ownedLiquids = this.findCapabilitiesByType(Liquid.class);
            boolean grow = false;
            for (Liquid owned : ownedLiquids) {
                if (acceptableLiquids.contains(owned)) {
                    grow = true;
                }
            }
            // Decrement the timer if the crop is nourished
            if (grow) {
                produceTimer -= 1;
            }
        }
    }
}
