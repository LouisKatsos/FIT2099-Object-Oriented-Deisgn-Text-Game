package game.actions.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

import game.actions.ReproduceAction;
import game.capabilities.OffspringCapable;

/**
 * Behaviour that allows an actor to produce offspring when eligible.
 * This behaviour checks if the associated {@link OffspringCapable} instance is ready
 * to reproduce. If so, it returns a {@link ReproduceAction}
 * 
 * Created by:
 * @author Vincent Ngo
 * Modified by:
 * @author Anthony Wilson
 */
public class ProduceOffSpringBehaviour implements Behaviour {

    /**
     * Reference to an object that can create offspring.
     */
    private final OffspringCapable offspringCapable;

    /**
     * Constructor with an entity capable of producing offspring.
     * 
     * @param offspringCapable the entity that can reproduce
     */
    public ProduceOffSpringBehaviour(OffspringCapable offspringCapable) {
        this.offspringCapable = offspringCapable;
    }
    
    /**
     * Returns a ReproduceAction to create offspring if the
     * offspringCapable is able to reproduce.
     * Returns null if the offspringCapable is currently unable to reproduce.
     *
     * @param actor the Actor enacting the behaviour
     * @param map   the map that actor is currently on
     * @return      an Action, or null if reproduction isn't possible
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        if (this.offspringCapable.canReproduce(map)) {
            return new ReproduceAction(this.offspringCapable);
        }
        return null;
    }

}
