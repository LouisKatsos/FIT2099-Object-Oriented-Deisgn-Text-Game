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

import game.actions.CureAction;
import game.actions.Cureable;
import game.actions.behaviours.ProduceOffSpringBehaviour;
import game.actors.turnplayers.TurnPlayer;
import game.actions.behaviours.WanderBehaviour;
import game.actors.statuseffects.EggStatusEffect;
import game.actors.statuseffects.RotStatusEffect;
import game.capabilities.Ability;
import game.capabilities.EggCapable;
import game.capabilities.GiftType;
import game.capabilities.Hatchable;
import game.grounds.crops.CropState;
import game.grounds.crops.Inheritree;
import game.items.Egg;

import java.util.Arrays;

/**
 * Class representing an Omen Sheep - a creature found in the Valley
 * that is affected by Crimson Rot and can lay {@link Egg}s.
 *
 * Created by:
 * @author Lucas Chan
 * Modified by:
 * @author Vincent Ngo
 * @author Louis Katsos
 * @author Oksana Bednina
 * @author Anthony Wilson
 */
public class OmenSheep extends Domesticable implements EggCapable, Hatchable, Cureable {
    /**
     * Define the number of turns between laying
     * a new {@link Egg}.
     */
    private static final int EGG_LAYING_PERIOD = 7;

    /**
     * Define the number of turns before the Crimson Rot
     * causes the Omen Sheep to die.
     */
    private static final int ROT_TIMER_MAXIMUM = 15;

    /**
     * Define the number of turns it takes for an
     * OmenSheep to hatch out of an {@link Egg}.
     */
    private static final int HATCHING_TIME = 3;
    
    /**
     * Define how much eating an Omen Sheep egg increases
     * maximum HP by.
     */
    private static final int EGG_HP_INCREASE_AMOUNT = 10;
    
    /**
     * Define the number of affection points needed to
     * domesticate an Omen Sheep.
     */
    private static final int DOMESTICATION_TARGET = 2;

    /**
     * Constructor for the {@link OmenSheep}.
     * Gives the Omen Sheep a name, display character, and 75HP.
     * Adds initial behaviours (for producing offspring and wandering).
     * Sets up egg-laying and rot timer functionality.
     * 
     * @param turnPlayer the {@link TurnPlayer} that this omen sheep uses to choose their behaviour
     */
    public OmenSheep(TurnPlayer turnPlayer) {
        super(
            "Omen Sheep",
            'm',
            75,
            Arrays.asList(
                GiftType.LIVESTOCK_FOOD,
                Ability.BLESSED
            ),
            turnPlayer);
        
        // Add initial behaviours
        this.addBehaviour(0, new ProduceOffSpringBehaviour(this));
        this.addBehaviour(1, new WanderBehaviour());
        
        // Set up Egg laying functionality
        this.addAttribute(GameActorAttributes.EGG_TIMER, new BaseActorAttribute(EGG_LAYING_PERIOD));
        this.addStatusEffect(new EggStatusEffect());
        
        // Set up rot timer functionality
        this.addAttribute(GameActorAttributes.ROT_TIMER, new BaseActorAttribute(ROT_TIMER_MAXIMUM));
        this.addStatusEffect(new RotStatusEffect());
    }

    /**
     * Cure an Omen Sheep, causing {@link Inheritree}s to bloom
     * in surrounding locations.
     * 
     * @param actor {@inheritDoc}
     * @param map {@inheritDoc}
     * @param location {@inheritDoc}
     * @param direction {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public String cure(Actor actor, GameMap map, Location location, String direction) {
        // Grow Inheritrees in adjacent locations
        for (Exit exit : location.getExits()) {
            if (exit.getDestination().canActorEnter(actor)) {
                Inheritree inheritree = new Inheritree();
                inheritree.setCropState(CropState.BLOOMED);
                exit.getDestination().setGround(inheritree);
            }
        }
        return String.format("Inheritrees were grown surrounding %s at %s", this, direction);
    }

    /**
     * {@inheritDoc}
     * Lay an Egg at the Omen Sheep's location.
     */
    @Override
    public void createOffspring(Actor actor, GameMap map) {
        Location location = map.locationOf(actor);
        location.addItem(new Egg(getHatchedActor(location), HATCHING_TIME, "Sheep Egg"));
        
        // Reset the egg timer
        actor.modifyAttribute(
            GameActorAttributes.EGG_TIMER,
            ActorAttributeOperations.UPDATE,
            actor.getAttributeMaximum(GameActorAttributes.EGG_TIMER)
        );
    }

    /**
     * {@inheritDoc}
     * An Omen Sheep can reproduce whenever its egg timer reaches 0.
     */
    @Override
    public boolean canReproduce(GameMap map) {
        return this.getAttribute(GameActorAttributes.EGG_TIMER) <= 0;
    }

    @Override
    public Hatchable getHatchedActor(Location location) {
        return new OmenSheep(this.getTurnPlayer());
    }

    /**
     * {@inheritDoc}
     * An Omen Sheep within an egg can always hatch.
     */
    @Override
    public boolean canHatch(Location currentEggLocation) {
        return true;
    }

    @Override
    public void hatch(Location location) {
        location.addActor(this);
    }

    /**
     * Consume the egg that this Omen Sheep is within.
     * Eating an Omen Sheep egg causes the consumer to
     * increase their maximum health by 10 points.
     */
    @Override
    public void eggEatEffects(Actor actor) {
        actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, EGG_HP_INCREASE_AMOUNT);
        
        Display display = new Display();
        display.println("Maximum HP of " + actor + " increased by " + EGG_HP_INCREASE_AMOUNT);
    }

    /**
     * {@inheritDoc}
     * For an Omen Sheep, the taming actor needs to
     * reach an affection level above a constant threshold.
     * 
     * @param actor {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public boolean isDomesticated(Actor actor) {
        return getAffectionScore(actor) >= this.DOMESTICATION_TARGET;
    }

    /**
     * {@inheritDoc}
     * Omen Sheep can be cured, hence a {@link CureAction} is
     * generated here if the conditions are right.
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        // Add the cure action to let other actors cure this Omen Sheep
        if (otherActor.hasCapability(Ability.CURE)) {
            actions.add(new CureAction(this, map.locationOf(this), direction));
        }

        return actions;
    }
}
