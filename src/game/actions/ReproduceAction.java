package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import game.capabilities.OffspringCapable;

/**
 * An action that allows an {@link OffspringCapable} parent to reproduce and create offspring.
 * This action invokes the reproduction logic defined in the parent implementing the
 * {@link OffspringCapable} interface and stores the location of reproduction.
 * 
 * Created by:
 * @author Vincent Ngo
 * Modified by:
 * @author Louis Katsos
 * @author Anthony Wilson
 */
public class ReproduceAction extends Action {

    /**
     * The parent capable of producing offspring.
     */
    private final OffspringCapable parent;

    /**
     * Constructs a new {@code ReproduceAction} for the given offspring-capable parent.
     *
     * @param parent the parent that is capable of reproducing
     */
    public ReproduceAction(OffspringCapable parent) {
        this.parent = parent;
    }

    /**
     * Cause the parent to reproduce.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        this.parent.createOffspring(actor, map);
        Location currentLocation = map.locationOf(actor);
        return actor + " reproduces at " + currentLocation;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " reproduces";
    }
}
