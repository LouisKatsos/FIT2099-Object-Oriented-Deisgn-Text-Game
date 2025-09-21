package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Class representing an Action to cure
 *
 * @author Lucas Chan
 */
public class CureAction extends Action {

    private Cureable cureable;
    private Location location;
    private String direction;

    /**
     * Constructor.
     *
     * @param cureable  the Cureable being cured
     * @param location  the Location of the Cureable
     * @param direction the direction of the Cureable from the Actor performing the Action (only used for display purposes)
     */
    public CureAction(Cureable cureable, Location location, String direction) {
        this.cureable = cureable;
        this.location = location;
        this.direction = direction;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return this.cureable.cure(actor, map, this.location, this.direction);
    }

    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s cures %s at %s", actor, this.cureable, this.direction);
    }
}
