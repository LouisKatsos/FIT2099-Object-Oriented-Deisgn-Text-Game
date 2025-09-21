package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;

/**
 * A class representing the soil in the valley
 *
 * @author Adrian Kristanto
 * Modified by:
 * Lucas Chan
 */
public class Soil extends Ground {

    /**
     * Constructor.
     */
    public Soil() {
        super('.', "Soil");
        this.addCapability(GroundCapabilities.PLANTABLE);
    }
}
