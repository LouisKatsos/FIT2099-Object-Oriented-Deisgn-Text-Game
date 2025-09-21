package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;

import game.actions.AttackAction;
import game.actors.turnplayers.TurnPlayer;

import java.util.TreeMap;

/**
 * The NPC class represents an {@link Actor} which is not
 * controlled by the player.
 *
 * Created by:
 * @author Lucas Chan
 * Modified by:
 * @author Vincent Ngo
 * @author Louis Katsos
 */
public abstract class NPC extends Actor {
    /**
     * Store the list of behaviours in a sorted TreeMap.
     */
    private final TreeMap<Integer, Behaviour> behaviours = new TreeMap<>();

    /**
     * Store the internal {@link TurnPlayer} that this NPC uses to select their behaviour
     */
    private TurnPlayer turnPlayer;

    /**
     * Constructor.
     *
     * @param name          the name of the NPC
     * @param displayChar   the character which will represent the NPC in the display
     * @param hitPoints     the NPC's starting hitpoints
     * @param turnPlayer    the {@link TurnPlayer} that this NPC uses to choose their behaviour
     */
    public NPC(String name, char displayChar, int hitPoints, TurnPlayer turnPlayer) {
        super(name, displayChar, hitPoints);
        this.turnPlayer = turnPlayer;
    }

    /**
     * {@inheritDoc}
     * NPCs use their internal {@link TurnPlayer} to select a
     * {@link Behaviour}, which selects an {@link Action} to perform.
     * 
     * @param actions {@inheritDoc}
     * @param lastAction {@inheritDoc}
     * @param map {@inheritDoc}
     * @param display {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        if (lastAction != null) {
            Action action = lastAction.getNextAction();
            if (action != null) return action;
        }
        return this.turnPlayer.playTurn(this, this.behaviours, map);
    }

    /**
     * Get the current {@link TurnPlayer} that
     * this NPC uses to select their behaviour.
     * 
     * @return the current {@link TurnPlayer} that this NPC uses
     */
    public TurnPlayer getTurnPlayer() {
        return turnPlayer;
    }

    /**
     * {@inheritDoc}
     * NPCs can be attacked by anything that is hostile to enemies,
     * so {@link AttackAction}s are generated appropriately.
     * 
     * @param otherActor {@inheritDoc}
     * @param direction {@inheritDoc}
     * @param map {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();

        // Allow actors that are hostile to enemies to attack this NPC
        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction, otherActor.getIntrinsicWeapon()));
        }

        return actions;
    }

    /**
     * Add a new behaviour to this NPC.
     * 
     * @param priority  The priority of the behaviour (lower number is a higher priority)
     * @param behaviour The new behaviour to add
     */
    protected void addBehaviour(int priority, Behaviour behaviour) {
        this.behaviours.put(priority, behaviour);
    }

    /**
     * Change a behaviour that this NPC may have.
     * 
     * @param key       The priority of the behaviour
     * @param behaviour The new behaviour
     */
    protected void changeBehaviour(int key, Behaviour behaviour) {
        this.behaviours.remove(key);
        addBehaviour(key, behaviour);
    }

    /**
     * Remove a behaviour that this NPC may have.
     * 
     * @param key The priority of the existing behaviour
     */
    protected void deleteBehaviour(int key) {
        this.behaviours.remove(key);
    }
}
