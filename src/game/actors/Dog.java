package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import game.actors.turnplayers.TurnPlayer;
import game.capabilities.GiftType;
import game.capabilities.Sellable;

import java.util.Arrays;

/**
 * Class representing a Dog - a usually-friendly
 * creature that makes a good pet.
 * Dogs are very loyal, and will wait patiently
 * for their owner if they aren't around.
 *
 * Created by:
 * @author Anthony Wilson
 */
public class Dog extends Domesticable implements Sellable {
    /**
     * Constructor for the {@link Dog}.
     * 
     * @param turnPlayer the {@link TurnPlayer} that this Dog uses to choose their behaviour
     */
    public Dog(TurnPlayer turnPlayer) {
        super(
            "Dog",
            'd',
            75,
            Arrays.asList(
                GiftType.DOG_TREAT
            ),
            turnPlayer
        );
    }

    /**
     * {@inheritDoc}
     * Dogs are immediately domesticated.
     * 
     * @param actor {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public boolean isDomesticated(Actor actor) {
        return true;
    }
    
    /**
     * Allows the specified buyer to purchase a Dog.
     * Purchasing a Dog adds it to the game map in the
     * immediate vicinity.
     *
     * @param buyer the actor buying the Dog
     * @param map {@inheritDoc}
     */
    public void buy(Actor buyer, GameMap map) {
        this.domesticate(buyer);
        
        // Add this Actor to an adjacent location on the map
        for (Exit exit : map.locationOf(buyer).getExits()) {
            Location nearby = exit.getDestination();
            if (!nearby.containsAnActor() && nearby.canActorEnter(this)) {
                nearby.addActor(this);
                break;
            }
        }
    }
}
