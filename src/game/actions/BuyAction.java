package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Merchant;
import game.capabilities.SellableFactory;
import game.capabilities.Sellable;

/**
 * Class representing an action to buy.
 *
 * @author Oksana Bednina
 */
public class BuyAction extends Action {

    private Merchant merchant;
    private final SellableFactory<? extends Sellable> factory;

    /**
     * Constructor.
     *
     * @param merchant the merchant selling the item
     * @param factory the SellableFactory producing the Item to be bought
     */
    public BuyAction(Merchant merchant, SellableFactory<?> factory) {
        this.merchant = merchant;
        this.factory = factory;
    }

    /**
     * Executes buying: deducts the item's price from the actor’s balance and applies
     * the effects of purchasing if the actor can afford the item.
     *
     * @param actor the actor performing the purchase
     * @param map the game map the actor is on
     * @return a string describing the outcome of buying attempt
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        // Create the item and call its buy method on the buyer
        Sellable sellable = this.factory.createSellable();
        sellable.buy(actor, map);
        
        // Apply the merchant-specific effects of buying this item
        this.factory.buyEffects(actor, this.merchant, map);
        
        // Transfer runes
        int price = this.factory.getPrice();
        actor.deductBalance(price);
        this.merchant.addBalance(price);
        
        return String.format("%s buys %s from %s", actor, this.factory, this.merchant);
    }

    /**
     * Returns a description to be displayed in the menu.
     *
     * @param actor the actor performing the purchase
     * @return a string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " buys " + this.factory + " from " + this.merchant;
    }
}
