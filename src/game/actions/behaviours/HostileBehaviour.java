package game.actions.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import game.actions.AttackAction;
import game.capabilities.Hostile;

import java.util.Random;

/**
 * Hostile behaviour causes NPCs to attack anything that can move.
 * 
 * Created by:
 * @author Anthony Wilson
 */
public class HostileBehaviour implements Behaviour {

    private final Random random = new Random();
    
    /**
     * The Hostile actor who is controlled by this behaviour.
     */
    private final Hostile hostileActor;

    /**
     * Construct the Hostile behaviour.
     * 
     * @param actor The Hostile actor who is controlled by this behaviour.
     */
    public HostileBehaviour(Hostile actor) {
        this.hostileActor = actor;
    }

    /**
     * Returns an AttackAction on a random actor nearby,
     * if there is one.
     *
     * @param actor the Actor enacting the behaviour
     * @param map   the map that actor is currently on
     * @return      an Action, or null if no AttackAction is possible
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        ActionList actions = new ActionList();

        // Check adjacent locations for actors
        for (Exit exit : map.locationOf(actor).getExits()) {
            Location destination = exit.getDestination();
            if (destination.containsAnActor()) {
                Actor target = destination.getActor();
                if (this.hostileActor.canAttack(target)) {
                    actions.add(new AttackAction(target, exit.getName()));
                }
            }
        }

        if (actions.size() > 0) {
            // Select a random AttackAction
            return actions.get(this.random.nextInt(actions.size()));
        }
        else {
            return null;
        }
    }
}