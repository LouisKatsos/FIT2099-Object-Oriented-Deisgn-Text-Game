package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.TeleportAction;
import game.actors.Status;

import java.util.HashMap;

/**
 * A class representing a Teleportation Circle
 *
 * @author Lucas Chan
 */
public class TeleportationCircle extends Ground {

    HashMap<String, Location> destinations = new HashMap<>();

    /**
     * Constructor.
     *
     * @param location a String describing the location of the Teleportation Circle
     * @param destinations a HashMap storing descriptions of locations which the Teleportation Circle can take you
     *                     and the Location
     */
    public TeleportationCircle(String location, HashMap<String, Location> destinations) {
        super('A', String.format("%s Teleportation Circle", location));
        this.destinations.putAll(destinations);
    }

    /**
     * Returns an ActionList which contains TeleportActions for each Location the
     * TeleportationCircle can teleport an Actor to if they have the CAN_TELEPORT capability
     * @param actor     the Actor acting
     * @param location  the current Location
     * @param direction the direction of the Ground from the Actor
     * @return an ActionList
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();

        if (actor.hasCapability(Status.CAN_TELEPORT)) {
            for (String key : this.destinations.keySet()) {
                actions.add(new TeleportAction(key, this.destinations.get(key)));
            }
        }

        return actions;
    }
}
