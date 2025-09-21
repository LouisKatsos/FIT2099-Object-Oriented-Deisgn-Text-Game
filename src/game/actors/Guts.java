package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;

import game.actions.ListenAction;
import game.actions.Listenable;
import game.actions.behaviours.HostileBehaviour;
import game.actors.turnplayers.TurnPlayer;
import game.actions.behaviours.WanderBehaviour;
import game.capabilities.Hostile;
import game.weapons.BareFist;

import java.util.ArrayList;

/**
 * Class representing Guts
 *
 * @author Anthony Wilson, Lucas Chan
 */
public class Guts extends NPC implements Listenable, Hostile {

    /**
     * Constructor for Guts.
     * Defines his intrinsic weapon and behaviours.
     * Guts is hostile towards anything near him.
     * 
     * @param turnPlayer    the {@link TurnPlayer} that Guts uses to choose their behaviour
     */
    public Guts(TurnPlayer turnPlayer) {
        super("Guts", 'g', 500, turnPlayer);
        this.setIntrinsicWeapon(new BareFist());
        this.addBehaviour(0, new HostileBehaviour(this));
        this.addBehaviour(1, new WanderBehaviour());
    }

    /**
     * {@inheritDoc}
     * Guts has a default monologue, and a special monologue
     * if the interacting actor is below 50HP.
     *
     * @param otherActor the actor interacting with Beorn
     * @param map {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public ArrayList<String> allowableMonologues(Actor otherActor, GameMap map) {
        ArrayList<String> monologues = new ArrayList<>();

        // Add a special monologue of the interacting actor less than 50HP.
        if (otherActor.hasAttribute(BaseActorAttributes.HEALTH) && otherActor.getAttribute(BaseActorAttributes.HEALTH) < 50) {
            monologues.add("WEAK! TOO WEAK TO FIGHT ME!");
        }

        monologues.add("RAAAAGH!");
        monologues.add("I'LL CRUSH YOU ALL!");

        return monologues;
    }

    /**
     * Check if the target actor can be attacked.
     * For Guts, return true if the target has more than
     * 50 HP.
     */
    @Override
    public boolean canAttack(Actor target) {
        return target.getAttribute(BaseActorAttributes.HEALTH) > 50;
    }

    /**
     * {@inheritDoc}
     * Guts can be listened to, hence a {@link ListenAction}
     * is generated.
     *
     * @param otherActor the actor interacting with Guts
     * @param direction the direction of Guts relative to the actor
     * @param map {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        // Generate ListenActions
        if (otherActor.hasCapability(Status.CAN_LISTEN)) {
            ArrayList<String> monologues = this.allowableMonologues(otherActor, map);
            if (!monologues.isEmpty()) {
                actions.add(new ListenAction(this, monologues, direction));
            }
        }

        return actions;
    }
}
