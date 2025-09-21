package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import game.actions.ListenAction;
import game.actions.Listenable;
import game.actions.behaviours.WanderBehaviour;
import game.actors.turnplayers.TurnPlayer;
import game.capabilities.GiftType;

import java.util.ArrayList;
import java.util.Arrays;

/**
 * Class representing a Mouse - a domesticable creature.
 *
 * Created by:
 * @author Oksana Bednina
 */
public class Mouse extends Domesticable implements Listenable {

    /**
     * Define the number of affection points needed to
     * domesticate a Mouse.
     */
    private static final int DOMESTICATION_TARGET = 10;

    /**
     * Constructor for the {@link Mouse}.
     * Defines its name, display character, and HP.
     * Adds initial behaviour to wander.
     * 
     * @param turnPlayer the {@link TurnPlayer} that this Mouse uses to choose their behaviour
     */
    public Mouse (TurnPlayer turnPlayer) {
        super(
            "Mouse",
            '`',
            75,
            Arrays.asList(),
            turnPlayer
        );
        this.addBehaviour(0, new WanderBehaviour());
    }

    /**
     * {@inheritDoc}
     * For a Mouse, the taming actor needs to reach an
     * affection level above a constant threshold.
     * 
     * @param actor {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public boolean isDomesticated(Actor actor) {
        return getAffectionScore(actor) >= DOMESTICATION_TARGET;
    }

    /**
     * {@inheritDoc}
     * Mice can only say "Squeak".
     * 
     * @param otherActor {@inheritDoc}
     * @param map {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public ArrayList<String> allowableMonologues(Actor otherActor, GameMap map) {
        ArrayList<String> monologues = new ArrayList<>();
        monologues.add("Squeak");
        return monologues;
    }

    /**
     * {@inheritDoc}
     * Mice can be listened to, hence a {@link ListenAction}
     * is generated.
     * 
     * @param otherActor {@inheritDoc}
     * @param direction {@inheritDoc}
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
