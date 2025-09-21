package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import game.effects.Effect;

/**
 * HurtEffect is an effect that hurts an {@link Actor} by a specified amount.
 *
 * @author Anthony Wilson
 */
public class HurtEffect implements Effect {
    
    /**
     * The number by which to hurt when the effect is applied
     */
    private final int amount;

    /**
     * Constructor for HurtEffect.
     *
     * @param amount the number by which to hurt when the effect is applied
     */
    public HurtEffect(int amount) {
        this.amount = amount;
    }

    /**
     * Applies the hurting effect to the specified actor.
     *
     * @param target the actor to be healed
     */
    @Override
    public void apply(Actor target) {
        target.hurt(amount);
    }

    /**
     * Returns a descriptive message indicating that the actor has been hurt.
     *
     * @param target the {@link Actor} receiving hurting effect
     * @return a string describing the result of the hurting effect
     */
    @Override
    public String effectString(Actor target) {
        return target + " has been hurt for " + amount + " hitpoints\n";
    }
}
