package game.grounds.liquids;

import edu.monash.fit2099.engine.positions.Ground;
import game.capabilities.Ability;

/**
 * A class representing the Water terrain type,
 * which supplies water as a liquid.
 * 
 * @author Louis Katsos
 */
public class Water extends Ground {

    /**
     * Constructor for water, defining a name and icon,
     * and adding liquid-related capabilities.
     */
    public Water() {
        super('~', "Water");
        this.addCapability(Liquid.HAS_WATER);
        this.addCapability(Ability.HAS_LIQUID);
    }
}
