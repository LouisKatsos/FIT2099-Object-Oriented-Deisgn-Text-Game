package game.effects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import game.actors.GameActorAttributes;
import game.effects.Effect;

/**
 * IncreaseAttackEffect is an effect that increases an {@link Actor}'s maximum attack power.
 *
 * @author Vincent Ngo
 */
public class IncreaseAttackEffect implements Effect {
    private final int amount;

    /**
     * Constructor for IncreaseAttackEffect.
     *
     * @param amount the number by which to increase the attack power when the effect is applied
     */
    public IncreaseAttackEffect(int amount) {
        this.amount = amount;
    }

    /**
     * Applies the effect to the specified actor by increasing their maximum attack power.
     *
     * @param target the actor whose attack power is to be increased
     */
    @Override
    public void apply(Actor target) {
        target.modifyAttributeMaximum(GameActorAttributes.ATTACK_POWER, ActorAttributeOperations.INCREASE, amount);
    }

    /**
     * Returns a descriptive string indicating that the actor's attack power has been increased.
     *
     * @param target the {@link Actor} receiving the effect
     * @return a string describing the result of the effect
     */
    @Override
    public String effectString(Actor target) {
        return target + " has its attack power increased by " + amount + "\n";
    }
}
