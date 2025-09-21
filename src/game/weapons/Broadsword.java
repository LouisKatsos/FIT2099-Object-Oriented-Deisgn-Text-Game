package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Sellable;

/**
 * Class representing a Broadsword weapon item.
 * When used to attack other actors, this weapon item deals 30 damage per
 * slash, with a 50% chance to hit the target.
 *
 * @author Oksana Bednina
 */
public class Broadsword extends WeaponItem implements Sellable {

    /**
     * Constructor.
     */
    public Broadsword() {
        super("Broadsword", 'b', 30, "slash", 50);
    }

    /**
     * Allows the specified buyer to buy the Broadsword, implementing classes define
     * what happens when the Broadsword is bought.
     *
     * @param buyer the actor buying the Broadsword
     */
    @Override
    public void buy(Actor buyer, GameMap map) {
        buyer.addItemToInventory(this);
        buyer.heal(10);
    }
}
