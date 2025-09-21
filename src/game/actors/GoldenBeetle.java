package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import game.actors.turnplayers.TurnPlayer;
import game.capabilities.*;
import game.items.Egg;
import game.actions.EatAction;
import game.actions.behaviours.FollowBehaviour;
import game.actions.behaviours.ProduceOffSpringBehaviour;
import game.actions.behaviours.WanderBehaviour;
import game.actors.statuseffects.EggStatusEffect;
import game.grounds.GroundCapabilities;

import java.util.ArrayList;
import java.util.Random;

/**
 * Class representing a Golden Beetle - a creature found in the Valley
 * that follows other Actors and can lay Golden {@link Egg}s.
 *
 * Created by:
 * @author Louis Katsos
 * Modified by:
 * @author Anthony Wilson
 * @author Lucas Chan
 */
public class GoldenBeetle extends NPC implements Hatchable, Consumable, EggCapable, Follower {
    /**
     * Define how much stamina eating the Golden Egg gives.
     */
    private final int EGG_STAM_HEAL_AMOUNT = 20;

    /**
     * Define how much health eating the Golden Beetle gives.
     */
    private final int CONSUME_HEALTH_HEAL_AMOUNT = 15;

    /**
     * Define how many runes eating the Golden Beetle gives.
     */
    private final int CONSUME_RUNE_VALUE = 1000;

    private Random rand = new Random();

    /**
     * Constructor for the {@link GoldenBeetle}.
     * 
     * @param turnPlayer the {@link TurnPlayer} that this golden beetle uses to choose their behaviour
     */
    public GoldenBeetle(TurnPlayer turnPlayer) {
        super("Golden Beetle", 'b', 25, turnPlayer);
        
        // Add initial behaviours
        this.addBehaviour(0, new ProduceOffSpringBehaviour(this));
        this.addBehaviour(1, new FollowBehaviour(this));
        this.addBehaviour(2, new WanderBehaviour());
        
        // Set up Egg laying functionality
        this.addAttribute(GameActorAttributes.EGG_TIMER, new BaseActorAttribute(5));
        this.addStatusEffect(new EggStatusEffect());
    }

    /**
     * Lay a Golden Egg at the Golden Beetle's location.
     */
    @Override
    public void createOffspring(Actor actor, GameMap map) {
        Location location = map.locationOf(actor);
        location.addItem(new Egg(getHatchedActor(location), 0, "Golden Egg"));
        
        // Reset the egg timer
        actor.modifyAttribute(
            GameActorAttributes.EGG_TIMER,
            ActorAttributeOperations.UPDATE,
            actor.getAttributeMaximum(GameActorAttributes.EGG_TIMER)
        );
    }

    @Override
    public boolean canReproduce(GameMap map) {
        return this.getAttribute(GameActorAttributes.EGG_TIMER) <= 0;
    }

    @Override
    public Hatchable getHatchedActor(Location location) {
        return new GoldenBeetle(this.getTurnPlayer());
    }

    /**
     * Check if this Golden Beetle within a Golden Egg can hatch.
     * The Golden Egg may only hatch if it is near cursed ground.
     * @see GroundCapabilities
     */
    @Override
    public boolean canHatch(Location currentEggLocation) {
        // Check if the egg is above cursed ground
        if (currentEggLocation.getGround().hasCapability((GroundCapabilities.CURSED))) {
            return true;
        }
        // Check if any of the adjacent ground tiles are cursed
        for (Exit exit : currentEggLocation.getExits()) {
            Location destination = exit.getDestination();
            if (destination.getGround().hasCapability(GroundCapabilities.CURSED))
                return true;
        }
        return false;
    }

    @Override
    public void hatch(Location location) {
        location.addActor(this);
    }

    /**
     * Consume this Golden Beetle.
     * Consuming a Golden Beetle heals the consumer by 15 points
     * and gives them 1000 runes.
     * Eating the Golden Beetle kills it.
     */
    @Override
    public void consume(Actor eater, GameMap map) {
        eater.heal(CONSUME_HEALTH_HEAL_AMOUNT);
        eater.addBalance(CONSUME_RUNE_VALUE);
        
        Display display = new Display();
        display.println(eater + " is healed and now has balance " + eater.getBalance());
        
        this.unconscious(map);
    }

    /**
     * Consume the Golden Egg that this beetle is within.
     * Eating a Golden Egg causes the consumer to recover 15 stamina.
     */
    @Override
    public void eggEatEffects(Actor consumer) {
        if (consumer.hasAttribute(BaseActorAttributes.STAMINA)) {
            consumer.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, EGG_STAM_HEAL_AMOUNT);
        }

        Display display = new Display();
        display.println(consumer + " regains Stamina!");
    }

    /**
     * {@inheritDoc}
     * GoldenBeetles choose any {@link Actor}
     * that is adjacent to them.
     * 
     * @param gameMap {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public Actor searchTarget(GameMap gameMap) {
        Location here = gameMap.locationOf(this);
        ArrayList<Actor> possibleTargets = new ArrayList<>();

        // Check adjacent locations for actors to follow
        for (Exit exit : here.getExits()) {
            Location destination = exit.getDestination();
            if (destination.containsAnActor() && destination.getActor().hasCapability(Status.FOLLOWABLE)) {
                possibleTargets.add(destination.getActor());
            }
        }

        // Return null if there are no adjacent actors
        if (possibleTargets.isEmpty()) return null;
        
        // Choose a random target if there are multiple
        return possibleTargets.get(rand.nextInt(possibleTargets.size()));
    }

    /**
     * {@inheritDoc}
     * Golden beetles can be eaten.
     * 
     * @param otherActor {@inheritDoc}
     * @param direction {@inheritDoc}
     * @param map {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor,direction,map);

        // Add the eat action (to allow another actor to eat this Golden Beetle.)
        if (otherActor.hasCapability(Ability.EAT)) {
            actions.add(new EatAction(this));
        }

        return actions;
    }
}
