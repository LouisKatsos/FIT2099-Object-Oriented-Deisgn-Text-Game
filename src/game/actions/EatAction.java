package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import game.capabilities.Consumable;

/**
 * An action that allows an actor to consume a {@link Consumable} item.
 * 
 * Created by:
 * @author Vincent Ngo
 * Modified by:
 * @author Louis Katsos
 * @author Anthony Wilson
 */
public class EatAction extends Action {

    /**
     * The item to be consumed.
     */
    private final Consumable consumable;

    /**
     * Constructs an EatAction for the consumable item.
     * 
     * @param consumable the item to be eaten
     */
    public EatAction(Consumable consumable) {
        this.consumable = consumable;
    }

    /**
     * Execute the EatAction, causing some effect
     * on the actor that consumes the consumable.
     * 
     * @see Consumable
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        this.consumable.consume(actor, map);
        return this.consumable + " has been eaten";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " eats " + this.consumable;
    }

}
