package game.actions;

import edu.monash.fit2099.engine.GameEntity;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.items.Talisman;

/**
 * Interface that represents a {@link GameEntity} which can be cured using a {@link Talisman}
 *
 * @author Lucas Chan
 */
public interface Cureable {

    /**
     * Cure the GameEntity
     *
     * @param actor     the Actor holding the Talisman who is curing the GameEntity
     * @param map       the GameMap which the Actor and GameEntity are on
     * @param location  the Location of the GameEntity being cured
     * @param direction the direction of the GameEntity from the Actor (only used for display purposes)
     * @return          a String to be displayed
     */
    public String cure(Actor actor, GameMap map, Location location, String direction);
}
