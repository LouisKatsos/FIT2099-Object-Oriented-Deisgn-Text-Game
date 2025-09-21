package game.utils;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Ability;

/**
 * A utility class providing helper methods for checking game-related conditions.
 *
 * Created by:
 * @author Vincent Ngo
 * Modified by:
 * @author Lucas Chan
 */
public class Helper {
    /**
     * Checks if the given location contains a GameEntity (Ground, Actor, or Item) with the specified Ability.
     *
     * @param location the location to check for
     * @param ability the ability to check for
     * @return true if any entity at the location has the ability, false otherwise
     */
    public static boolean entityHasAbility(Location location, Ability ability) {
        Ground ground = location.getGround();
        if (ground != null && ground.hasCapability(ability)) {
            return true;
        }

        Actor actor = location.getActor();
        if (actor != null && actor.hasCapability(ability)) {
            return true;
        }

        for (Item item : location.getItems()) {
            if (item.hasCapability(ability)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Get the name of an exit that an adjacent actor is on.
     * 
     * @param from The subject actor, that each direction is relative to
     * @param to   An actor adjacent to the subject that the returned direction points towards
     * @param map  The map that the actors are on
     * @return     The name of the exit that the "to" actor is on.
     */
    public static String getDirection(Actor from, Actor to, GameMap map) {
        for (Exit exit : map.locationOf(from).getExits()) {
            Location destination = exit.getDestination();
            if (destination.containsAnActor() && destination.getActor() == to) {
                return exit.getName();
            }
        }
        return null;
    }
}

