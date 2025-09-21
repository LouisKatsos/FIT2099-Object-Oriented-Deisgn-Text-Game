package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import game.actions.Cureable;
import game.actions.CureAction;
import game.actors.turnplayers.TurnPlayer;
import game.utils.Helper;
import game.capabilities.OffspringCapable;
import game.actions.behaviours.ProduceOffSpringBehaviour;
import game.actions.behaviours.WanderBehaviour;
import game.actors.statuseffects.RotStatusEffect;
import game.capabilities.Ability;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Class representing a Spirit Goat.
 *
 * Created by:
 * @author Lucas Chan
 * Modified by:
 * @author Vincent Ngo
 * @author Louis Katsos
 * @author Anthony Wilson
 */
public class SpiritGoat extends NPC implements OffspringCapable, Cureable {
    /**
     * Define the number of turns before the Crimson Rot
     * causes the Omen Sheep to die.
     */
    private static final int ROT_TIMER_MAXIMUM = 10;

    /**
     * Constructor for a {@link SpiritGoat}.
     * Adds initial behaviours and sets up the rot timer.
     * 
     * @param turnPlayer the {@link TurnPlayer} that this spirit goat uses to choose their behaviour
     */
    public SpiritGoat(TurnPlayer turnPlayer) {
        super("Spirit Goat", 'y', 50, turnPlayer);
        
        // Add initial behaviours
        addBehaviour(0, new ProduceOffSpringBehaviour(this));
        addBehaviour(1, new WanderBehaviour());
        
        // Set up rot timer functionality
        this.addAttribute(GameActorAttributes.ROT_TIMER, new BaseActorAttribute(ROT_TIMER_MAXIMUM));
        this.addStatusEffect(new RotStatusEffect());
    }

    /**
     * Cure a Spirit Goat, causing its rot timer to reset.
     */
    @Override
    public String cure(Actor actor, GameMap map, Location location, String direction) {
        this.modifyAttribute(
            GameActorAttributes.ROT_TIMER,
            ActorAttributeOperations.UPDATE,
            this.getAttributeMaximum(GameActorAttributes.ROT_TIMER)
        );
        return String.format("%s at %s was treated for the effects of the Crimson Rot", this, direction);
    }

    /**
     * Produce Spirit Goat offspring in a random
     * location adjacent to this Spirit Goat.
     */
    @Override
    public void createOffspring(Actor actor, GameMap map) {
        // Get all available locations to add offspring
        List<Location> openSpawnLocations = new ArrayList<>();
        for (Exit exit : map.locationOf(this).getExits()) {
            Location destination = exit.getDestination();
            if (!destination.containsAnActor()) {
                openSpawnLocations.add(destination);
            }
        }
        // Exit early if no locations are available
        if (openSpawnLocations.isEmpty()) {
            return;
        }
        
        // Choose a random location to add offspring
        Location spawnLocation = openSpawnLocations.get(new Random().nextInt(openSpawnLocations.size()));
        
        // Add offspring to the spawn location
        SpiritGoat child = new SpiritGoat(this.getTurnPlayer());
        map.addActor(child, spawnLocation);
        
        Display display = new Display();
        display.println(child + " was born at " + spawnLocation);
    }

    /**
     * Check if a Spirit Goat can reproduce.
     * Spirit Goats can reproduce if they are adjacent to something that is blessed.
     * @see Ability
     */
    @Override
    public boolean canReproduce(GameMap map) {
        // Check surroundings for anything that is blessed
        for (Exit exit : map.locationOf(this).getExits()) {
            if (Helper.entityHasAbility(exit.getDestination(), Ability.BLESSED)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        // Add the cure action to let other actors cure this Spirit Goat
        if (otherActor.hasCapability(Ability.CURE)) {
            actions.add(new CureAction(this, map.locationOf(this), direction));
        }

        return actions;
    }
}



