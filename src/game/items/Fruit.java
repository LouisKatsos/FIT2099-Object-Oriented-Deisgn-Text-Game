package game.items;

import java.util.List;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

import game.actions.EatAction;
import game.capabilities.Ability;
import game.capabilities.Consumable;
import game.capabilities.GiftType;
import game.effects.Effect;

/**
 * The Fruit class is a type of Item that is
 * consumable and makes good livestock food.
 * 
 * @author Louis Katsos
 * @author Anthony Wilson
 */
public class Fruit extends Item implements Consumable {
    /**
     * Store a list of effects that should occur when the fruit is eaten
     */
    private final List<Effect> eatEffects;

    /**
     * Constructor for Fruit, giving it an
     * icon and gift type.
     * 
     * @param name the name of this Fruit
     * @param eatEffects a list of effects that should occur when this fruit is eaten
     */
    public Fruit(String name, List<Effect> eatEffects) {
        super(name, 'o', true);
        
        // Livestock (such as sheep & cows) like fruit
        this.addCapability(GiftType.LIVESTOCK_FOOD);
        
        this.eatEffects = eatEffects;
    }

    /**
     * Consume the Fruit, causing any applicable effects.
     * 
     * @param actor {@inheritDoc}
     * @param map {@inheritDoc}
     */
    @Override
    public void consume(Actor actor, GameMap map) {
        //actor.heal(10);
        for(Effect effect : this.eatEffects) {
            effect.apply(actor);
        }
        actor.removeItemFromInventory(this);
    }

    /**
     * {@inheritDoc}
     * Fruit can be consumed, so generate an
     * {@link EatAction} if applicable.
     * 
     * @param owner {@inheritDoc}
     * @param map {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);

        // If the owner can eat things, generate an EatAction
        if (owner.getItemInventory().contains(this) && owner.hasCapability(Ability.EAT)) {
            actions.add(new EatAction(this));
        }
        return actions;
    }
}
