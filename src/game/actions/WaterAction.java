package game.actions;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import game.grounds.liquids.Liquid;
import game.capabilities.LiquidStorable;

/**
 * Define an {@link Action} for providing a {@link Liquid}
 * to a {@link GameEntity}.
 * 
 * @author Louis Katsos
 */
public class WaterAction extends Action {
    /**
     * Store the target to be watered.
     */
    GameEntity target;
    
    /**
     * Store the container that the liquid comes out of.
     */
    LiquidStorable container;
    
    /**
     * Constructor for a WaterAction.
     * Store a {@link LiquidStorable} container and a
     * target to give the internal {@link Liquid} to.
     * 
     * @param target the target to provide a liquid to
     * @param container a container that is supplying the liquid
     */
    public WaterAction(GameEntity target, LiquidStorable container){
        this.target = target;
        this.container = container;
    }

    /**
     * Perform a WaterAction, adding the given
     * {@link Liquid} to the target {@link GameEntity}.
     * 
     * @param actor {@inheritDoc}
     * @param map {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        for (Liquid liquid : container.getLiquids()){
            target.addCapability(liquid);
        }
        container.pour();
        return target + " has been watered with " + container;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " waters " + target + " with " + container;
    }
}
