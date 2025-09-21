package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An interface for objects that are capable of being sold.
 * @author Oksana Bednina
 */
public interface Sellable {

    /**
     * Allows the specified buyer to buy the Sellable, implementing classes define
     * what happens when the Sellable is sold.
     *
     * @param buyer the actor buying the Sellable
     * @param map the map where the purchase takes place
     */
    public void buy(Actor buyer, GameMap map);
}
