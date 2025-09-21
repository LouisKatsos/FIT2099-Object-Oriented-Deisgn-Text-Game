package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import game.actions.ListenAction;
import game.actions.Listenable;
import game.actions.behaviours.HostileBehaviour;
import game.actions.behaviours.WanderBehaviour;
import game.actors.turnplayers.TurnPlayer;
import game.capabilities.GiftType;
import game.capabilities.Hostile;
import game.weapons.Hoof;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

/**
 * Class representing a Cow - a domesticable creature that can
 * attack with probability 50% unless domesticated.
 *
 * Created by:
 * @author Oksana Bednina
 */
public class Cow extends Domesticable implements Listenable, Hostile {

    /**
     * Define the number of affection points needed to
     * domesticate a Cow.
     */
    private static final int DOMESTICATION_TARGET = 1;

    /**
     * Constructor for the {@link Cow}.
     * Defines its name, display character, and HP.
     * Sets its intrinsic weapon to {@link Hoof}.
     * Adds initial behaviours to attack anything or wander.
     * 
     * @param turnPlayer the {@link TurnPlayer} that this Cow uses to choose their behaviour
     */
    public Cow (TurnPlayer turnPlayer) {
        super(
            "Cow",
            'c',
            120,
            Arrays.asList(
                GiftType.LIVESTOCK_FOOD
            ),
            turnPlayer
        );
        this.setIntrinsicWeapon(new Hoof());
        this.addBehaviour(0, new HostileBehaviour(this));
        this.addBehaviour(1, new WanderBehaviour());
    }

    /**
     * {@inheritDoc}
     * For a Cow, the taming actor needs to reach an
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
     * Cows can only say "Moo".
     * 
     * @param otherActor {@inheritDoc}
     * @param map {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public ArrayList<String> allowableMonologues(Actor otherActor, GameMap map) {
        ArrayList<String> monologues = new ArrayList<>();
        monologues.add("Moo");
        return monologues;
    }

    /**
     * {@inheritDoc}
     * For Cow, return true with a 50% chance unless domesticated.
     * 
     * @param target {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public boolean canAttack(Actor target) {
        Random random = new Random();
        return random.nextDouble() > 0.5;
    }

    /**
     * {@inheritDoc}
     * Cows can be listened to, hence a {@link ListenAction}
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
