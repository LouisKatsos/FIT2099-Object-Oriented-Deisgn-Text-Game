package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.ArrayList;

/**
 * Interface which represents an {@link game.actors.NPC} that can be listened to
 *
 * @author Lucas Chan
 */
public interface Listenable {

    /**
     * Gets the monologue pool of a Listenable NPC under the current conditions
     *
     * @param otherActor the Actor listening to the Listenable
     * @param map the GameMap the Actor is on
     * @return an ArrayList of monologues
     */
    public ArrayList<String> allowableMonologues(Actor otherActor, GameMap map);
}
