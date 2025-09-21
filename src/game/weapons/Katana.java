package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Sellable;

/**
 * Class representing a Katana weapon item.
 * When used to attack other actors, this weapon item delivers 50 damage per
 * hit, with a 60% chance to hit the target.
 *
 * @author Oksana Bednina
 */
public class Katana extends WeaponItem implements Sellable {

    /**
     * Constructor.
     */
    public Katana() {
        super("Katana", 'j', 50, "hit", 60);
    }

    /**
     * Allows the specified buyer to buy the Katana, implementing classes define
     * what happens when the Katana is bought.
     *
     * @param buyer the actor buying the Katana
     */
    @Override
    public void buy(Actor buyer, GameMap map) {
        buyer.addItemToInventory(this);
        buyer.hurt(25);
    }
}
