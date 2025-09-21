package game.capabilities;

import game.grounds.liquids.Liquid;

import java.util.List;

/**
 * Define an interface for entities (containers) that can
 * store a {@link Liquid} inside of them (primarily for
 * transferring liquids).
 * 
 * @author Louis Katsos
 */
public interface LiquidStorable {

    /**
     * Add a {@link Liquid} into this entity.
     * 
     * @param liquid the liquid to add
     */
    void fill(Enum<Liquid> liquid);
    
    /**
     * Remove the liquid from this container.
     */
    void pour();

    /**
     * Get a list of {@link Liquid}s currently within
     * this container.
     * 
     * @return a list of liquids in this entity
     */
    List<Liquid> getLiquids();
}
