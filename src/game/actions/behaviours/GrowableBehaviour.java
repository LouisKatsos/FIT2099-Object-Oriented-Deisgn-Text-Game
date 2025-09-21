package game.actions.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.GrowAction;
import game.capabilities.Growable;

/**
 * Growable Behaviour is behaviour that causes a growable actor to grow.
 *
 * @author Vincent Ngo
 */
public class GrowableBehaviour implements Behaviour {

    private final Growable growableActor;

    /**
     * Constructor for GrowableBehaviour.
     *
     * @param growableActor the actor that can grow
     */
    public GrowableBehaviour(Growable growableActor) {
        this.growableActor = growableActor;
    }

    /**
     * Returns a {@link GrowAction} that will trigger the actor's growth process.
     *
     * @param actor the actor taking the action
     * @param map the map the actor is currently on
     * @return a {@link GrowAction} for this actor
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        return(new GrowAction(growableActor));
    }
}
