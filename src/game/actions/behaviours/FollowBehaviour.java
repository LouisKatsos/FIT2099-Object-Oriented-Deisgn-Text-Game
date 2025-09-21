package game.actions.behaviours;

import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Behaviour;
import game.actors.Status;
import game.capabilities.Follower;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * A class that generates a {@link edu.monash.fit2099.engine.actions.MoveActorAction}
 * that will move the actor one step closer to a target Actor.
 * Based on FollowBehaviour from Mars demo game.
 * @see edu.monash.fit2099.demo.mars.behaviours.FollowBehaviour
 *
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author Louis Katsos
 * @author Anthony Wilson
 * @author Lucas Chan
 */
public class FollowBehaviour implements Behaviour {

    /**
     * The entity that is following
     */
    private Follower follower;

    /**
     * An {@link Actor} to follow
     */
    private Actor target;

    private Random rand = new Random();

    /**
     * Constructor for {@link FollowBehaviour}.
     * 
     * @param follower The entity that is following an {@link Actor}
     */
    public FollowBehaviour(Follower follower) {
        this.follower = follower;
    }

    /**
     * Returns a MoveAction to move closer to the target actor, if possible.
     * Attempts to find a new target if there is currently none.
     * If no movement is possible, returns null.
     *
     * @param actor the Actor enacting the behaviour (usually the follower themselves)
     * @param map   the map that actor is currently on
     * @return      an Action, or null if no MoveAction is possible
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        // Location of follower
        Location here = map.locationOf(actor);
        
        // Update the target, if possible
        if (this.target == null) {
            this.target = this.follower.searchTarget(map);
            if (this.target == null) return null;
        }

        // Unlink the target if they aren't on the map anymore
        if (!map.contains(this.target)) {
            this.target = null;
            return null;
        }

        // Location of target
        Location there = map.locationOf(this.target);

        // Choose an exit that gets the actor closer to the target
        int currentDistance = distance(here, there);

        HashMap<Integer, ArrayList<Exit>> destinations = new HashMap<>();
        for (Exit exit : here.getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(actor)) {
                int newDistance = distance(destination, there);
                if (newDistance < currentDistance) {
                    if (!destinations.containsKey(newDistance)) destinations.put(newDistance, new ArrayList<>());
                    destinations.get(newDistance).add(exit);
                }
            }
        }

        // Randomly chooses an exit which minimises the manhattan distance to the target
        if (destinations.isEmpty()) return new DoNothingAction();
        HashMap.Entry<Integer, ArrayList<Exit>> entry = destinations.entrySet().iterator().next();
        Exit exit = entry.getValue().get(this.rand.nextInt(entry.getValue().size()));
        return new MoveActorAction(exit.getDestination(), "towards " + target, exit.getName());
    }

    /**
     * Compute the Manhattan distance between two locations.
     *
     * @param a the first location
     * @param b the first location
     * @return the number of steps between a and b if you only move in the four cardinal directions.
     */
    private int distance(Location a, Location b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }
}
