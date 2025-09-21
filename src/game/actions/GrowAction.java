package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Growable;

/**
 * GrowAction class extending Action abstract class.
 *
 * @author Vincent Ngo
 * Modified by:
 * @author Oksana Bednina
 */
public class GrowAction extends Action {
    private final Growable growable;

    /**
     * Constructor for GrowAction.
     *
     * @param growable the target to grow when the action is executed
     */
    public GrowAction(Growable growable) {
        this.growable = growable;
    }

    /**
     * Executes the growth logic.
     *
     * @param actor the actor performing the action
     * @param map the current game map
     * @return an empty string
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return menuDescription(actor) + growable.grow(growable);
    }

    /**
     * Returns a string description of the GrowAction to use in the menu.
     *
     * @param actor actor performing the action
     * @return a string describing GrowAction
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " is growing...\n";
    }
}
