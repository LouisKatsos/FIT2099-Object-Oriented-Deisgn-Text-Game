package game.items;

import edu.monash.fit2099.engine.items.Item;
import game.capabilities.Ability;

/**
 * A class representing a Talisman that an actor can pick up and drop
 *
 * @author Adrian Kristanto
 * Modified by:
 * @author Lucas Chan
 */
public class Talisman extends Item {

    /**
     * Constructor.
     */
    public Talisman() {
        super("Talisman", 'o', true);
        this.addCapability(Ability.CURE);
    }
}
