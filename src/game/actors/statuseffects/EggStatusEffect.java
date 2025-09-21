package game.actors.statuseffects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.positions.Location;

import game.actors.GameActorAttributes;

/**
 * Class representing an egg-laying status effect.
 * This status counts down the egg timer that
 * controls when an {@link game.capabilities.EggCapable}
 * can lay an {@link game.items.Egg}.
 * 
 * Created by:
 * @author Vincent Ngo
 * Modified by:
 * @author Anthony Wilson
 */
public class EggStatusEffect extends StatusEffect {
    
    /**
     * Constructor for {@link EggStatusEffect}.
     */
    public EggStatusEffect() {
        super("Egg");
    }
    
    /**
     * Process the passage of time for the {@code EggStatusEffect},
     * reducing the egg timer by one.
     */
    @Override
    public void tick(Location location, Actor actor) {
        actor.modifyAttribute(GameActorAttributes.EGG_TIMER, ActorAttributeOperations.DECREASE, 1);
    }
}
