package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Merchant;

/**
 * A factory interface for creating Sellable objects.
 *
 * @param <S> the {@link Sellable} produced by this factory
 *
 * @author Oksana Bednina
 */
public interface SellableFactory<S extends Sellable> {

    /**
     * Returns the price of the Sellable produced by this factory.
     *
     * @return the rune cost of the Sellable
     */
    public int getPrice();

    /**
     * Applies any merchant-specific effects that occur when a buyer purchases the Sellable.
     *
     * @param otherActor the actor buying the Sellable
     * @param merchant the merchant selling the Sellable
     * @param map the current game map
     */
    public void buyEffects(Actor otherActor, Merchant merchant, GameMap map);

    /**
      * Creates a new instance of a sellable object.
      *
      * @return a new Sellable object
      */
    public S createSellable();

    /**
     * Returns the string representation of the Sellable being sold.
     *
     * @return a string describing the Sellable
     */
    public String toString();
}