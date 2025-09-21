package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import game.effects.Effect;

/**
 * HealEffect is an effect that heals an {@link Actor} by a specified amount.
 *
 * @author Vincent Ngo
 */
public class HealEffect implements Effect {
    
    /**
     * The number by which to heal when the effect is applied
     */
    private final int amount;

    /**
     * Constructor for HealEffect.
     *
     * @param amount the number by which to heal when the effect is applied
     */
    public HealEffect(int amount) {
        this.amount = amount;
    }

    /**
     * Applies the healing effect to the specified actor.
     *
     * @param target the actor to be healed
     */
    @Override
    public void apply(Actor target) {
        target.heal(amount);
    }

    /**
     * Returns a descriptive message indicating that the actor has been healed.
     *
     * @param target the {@link Actor} receiving healing effect
     * @return a string describing the result of the healing effect
     */
    @Override
    public String effectString(Actor target) {
        return target + " has been healed for " + amount + " hitpoints\n";
    }
}
