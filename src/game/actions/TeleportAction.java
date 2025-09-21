package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Class representing an Action to Teleport
 *
 * @author Lucas Chan
 */
public class TeleportAction extends Action {

    private String locationDescription;
    private Location location;

    /**
     * Constructor.
     *
     * @param locationDescription a String describing the Location being teleported to
     * @param location the Location being teleported to
     */
    public TeleportAction(String locationDescription, Location location) {
        this.locationDescription = locationDescription;
        this.location = location;
    }

    /**
     * Teleports the Actor to the Location.
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a description of what happened (the result of the action being performed) that can be displayed to the user.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        map.removeActor(actor);
        this.location.map().addActor(actor, this.location);
        return String.format("%s teleports to %s", actor, this.locationDescription);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s teleports to %s", actor, this.locationDescription);
    }
}
