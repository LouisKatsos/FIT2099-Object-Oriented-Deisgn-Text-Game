package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import game.items.Seed;

/**
 * Class representing an Action to plant
 *
 * Created by:
 * @author Lucas Chan
 */
public class PlantAction extends Action {
    /**
     * The Seed item that will be planted
     */
    private Seed seed;

    /**
     * Constructor.
     *
     * @param seed the Seed being planted
     */
    public PlantAction(Seed seed) {
        this.seed = seed;
    }

    /**
     * Plant the seed on the game map.
     * 
     * @see Seed
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return this.seed.plant(actor, map);
    }

    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s plants %s", actor, this.seed);
    }
}
