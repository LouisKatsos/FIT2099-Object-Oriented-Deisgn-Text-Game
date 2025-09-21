package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.BuyAction;
import game.actors.turnplayers.TurnPlayer;
import game.capabilities.Sellable;
import game.capabilities.SellableFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * An abstract class representing a Merchant.
 *
 * @author Oksana Bednina
 */
public abstract class Merchant extends NPC{

    private final List<SellableFactory<? extends Sellable>> sellableFactories = new ArrayList<>();

    /**
     * Constructor for a {@link Merchant}.
     *
     * @param name        the name of the Merchant
     * @param displayChar the character which will represent the Merchant in the display
     * @param hitPoints   the Merchant's starting hitpoints
     * @param turnPlayer  the {@link TurnPlayer} that this Merchant uses to choose their behaviour
     */
    public Merchant(String name, char displayChar, int hitPoints, TurnPlayer turnPlayer) {
        super(name, displayChar, hitPoints, turnPlayer);
    }

    /**
     * Adds a factory to the list of item factories producing what the merchant can sell.
     *
     * @param factory an item factory
     */
    public void addSellableFactory(SellableFactory<?> factory) {
        this.sellableFactories.add(factory);
    }

    /**
     * Returns a list of item factories the merchant uses to produce items for sale.
     *
     * @return list of item factories
     */
    protected List<SellableFactory<?>> getSellableFactories() {
        return sellableFactories;
    }

    /**
     * {@inheritDoc}
     * {@link Merchant}s generate BuyActions for nearby Actors if the purchasing conditions are met.
     *
     * @param otherActor the actor interacting with the merchant
     * @param direction  {@inheritDoc}
     * @param map        {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        // Add BuyActions
        if (otherActor.hasCapability(Status.CAN_BUY)) {
            for (SellableFactory<?> factory : this.getSellableFactories()) {
                // Check if the buyer has enough currency to purchase the product
                if (otherActor.getBalance() >= factory.getPrice()) {
                    actions.add(new BuyAction(this, factory));
                }
            }
        }

        return actions;
    }
}
