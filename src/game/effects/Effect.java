package game.effects;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * Effect class representing a generic effect that can be applied to an {@link Actor}.
 *
 * @author Vincent Ngo
 */
public interface Effect {

    /**
     * Applies effect to the specified actor.
     *
     * @param target the actor to which the effect is applied
     */
    void apply(Actor target);

    /**
     * Returns a string description of this effect applied to the specified actor.
     *
     * @param target the actor the effect is being applied to
     * @return a string description of this effect applied to the specified actor
     */
    String effectString(Actor target);
}
