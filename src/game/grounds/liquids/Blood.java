package game.grounds.liquids;

import edu.monash.fit2099.engine.positions.Ground;
import game.capabilities.Ability;

/**
 * A class representing the Blood terrain type,
 * which supplies blood as a liquid.
 * 
 * @author Louis Katsos
 */
public class Blood extends Ground {

    /**
     * Constructor for blood, defining a name and icon,
     * and adding liquid-related capabilities.
     */
    public Blood() {
        super('%', "Blood");
        this.addCapability(Liquid.HAS_BLOOD);
        this.addCapability(Ability.HAS_LIQUID);
    }
}
