package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import game.grounds.liquids.Liquid;
import game.capabilities.LiquidStorable;

/**
 * Define an {@link Action} for adding a {@link Liquid}
 * into a {@link LiquidStorable}.
 * 
 * @author Louis Katsos
 */
public class FillLiquidAction extends Action {
    /**
     * Store the liquid to add into the container
     */
    private Liquid liquidToFill;
    
    /**
     * Store a reference to the container to fill
     */
    private LiquidStorable container;
    
    /**
     * Constructor for a FillLiquidAction.
     * Store a {@link LiquidStorable} container and a
     * {@link Liquid} to put into it.
     * 
     * @param liquid a liquid to put into the container
     * @param container a container to fill with the liquid
     */
    public FillLiquidAction(Liquid liquid, LiquidStorable container){
        this.liquidToFill = liquid;
        this.container = container;
    }
    
    /**
     * Perform a FillLiquidAction, adding the given
     * {@link Liquid} into the {@link LiquidStorable} container.
     * 
     * @param actor {@inheritDoc}
     * @param map {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        container.fill(liquidToFill);
        return actor + " filled " + container + " with " + liquidToFill;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " fills " + container + " with " + liquidToFill;
    }
}
