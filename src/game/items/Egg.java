package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import game.actions.EatAction;
import game.capabilities.Ability;
import game.capabilities.Consumable;
import game.capabilities.GiftType;
import game.capabilities.Hatchable;

/**
 * A class representing an egg item that can hatch into an actor or be consumed by an actor.
 * The egg can only hatch after a specified number of turns on the ground and under certain conditions.
 * It also provides effects when consumed.
 * 
 * Created by:
 * @author Vincent Ngo
 * Modified by:
 * @author Louis Katsos
 * @author Anthony Wilson
 */
public class Egg extends Item implements Consumable {
    /**
     * The number of turns (or gameticks) that this egg has spent on the ground.
     */
    private int turnsOnGround = 0;
    
    /**
     * The hatchable entity within the egg.
     */
    private final Hatchable hatchable;
    
    /**
     * The number of tuns required for this egg to hatch.
     */
    private final int hatchingTime;
    
    /**
     * The name of this egg.
     */
    private final String name;

    /**
     * Constructor to create an Egg object.
     *
     * @param hatchable     The {@link Hatchable} entity that this egg will hatch into.
     * @param hatchingTime  The number of turns required before hatching.
     * @param name          The display name of the egg.
     */
    public Egg(Hatchable hatchable, int hatchingTime, String name) {
        super("Egg", '0', true);
        this.hatchable = hatchable;
        this.hatchingTime = hatchingTime;
        this.name = name;
        this.addCapability(GiftType.DOG_TREAT);
    }

    /**
     * Inform an egg about the passage of time,
     * incrementing its hatching timer and
     * hatching at the right time.
     */
    @Override
    public void tick(Location currentLocation) {
        // Increment the hatching timer
        this.turnsOnGround++;
    
        Display display = new Display();
        if (this.turnsOnGround > this.hatchingTime) {
            
            // Check if the hatchable's hatching conditions are satisfied
            if (this.hatchable.canHatch(currentLocation) && !currentLocation.containsAnActor()) {
                // Hatch the egg
                this.hatchable.hatch(currentLocation);
                currentLocation.removeItem(this);
                display.println(this.hatchable + " has hatched from " + this + " at " + currentLocation);
                
            } else {
                display.println(this + " could not hatch at " + currentLocation);
            }
        }
    }

    /**
     * Generate a list of allowable actions that can be performed
     * on an egg, such as eating it.
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);

        // If the owner can eat things, generate an EatAction
        if (owner.getItemInventory().contains(this) && owner.hasCapability(Ability.EAT)) {
            actions.add(new EatAction(this));
        }
        
        return actions;
    }

    /**
     * Define what happens when an egg is consumed.
     * Generic eggs have no general effects, but different hatchables
     * can define what happens when their egg is eaten.
     */
    @Override
    public void consume(Actor consumer, GameMap map) {
        this.hatchable.eggEatEffects(consumer);
        consumer.removeItemFromInventory(this);
    }

    @Override
    public String toString() {
        return this.name;
    }

}
