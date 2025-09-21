package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.items.Item;

import game.capabilities.Affectionate;

/**
 * An action that allows an actor to give an
 * {@link Item} to an {@link Affectionate} entity.
 * 
 * Created by:
 * @author Anthony Wilson
 */
public class GiftAction extends Action {

    /**
     * The item to be given.
     */
    private final Item gift;

    /**
     * The entity being offered the gift.
     */
    private final Affectionate receiver;

    /**
     * Constructs an GiftAction for the item.
     * 
     * @param gift the item to be given
     * @param receiver the entity that receives the gift
     */
    public GiftAction(Item gift, Affectionate receiver) {
        this.gift = gift;
        this.receiver = receiver;
    }

    /**
     * {@inheritDoc}
     * Executing the GiftAction causes some effect
     * on the entity that receives the gift.
     * 
     * @see Affectionate
     * @param actor {@inheritDoc}
     * @param map {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String message = this.receiver.receiveGift(actor, map, this.gift);
        return actor + " gave " + this.gift + " to " + this.receiver + ".\n" + message;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " gives " + this.gift + " to " + this.receiver;
    }

}
