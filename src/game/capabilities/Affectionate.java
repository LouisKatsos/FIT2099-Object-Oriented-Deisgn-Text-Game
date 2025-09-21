package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An interface for entities that show affection
 * towards other {@link Actor}s.
 * 
 * Created by:
 * @author Anthony Wilson
 */
public interface Affectionate {
    /**
     * Obtain the current affection score for a given {@link Actor}.
     * 
     * @param actor the actor who's score is to be returned
     * @return the quantity of affection points assigned to this actor
     */
    int getAffectionScore(Actor actor);
    
    /**
     * Defines what happens when an {@link Actor}
     * does something nice/positive to this entity.
     * 
     * @param actor the actor that does something positive
     * @return a message saying what happened when affection was increased
     */
    String increaseAffection(Actor actor);
    
    /**
     * Defines what happens when an {@link Actor}
     * does something bad/negative to this entity.
     * 
     * @param actor the actor that does something negative
     * @return a message saying what happened when affection was decreased
     */
    String decreaseAffection(Actor actor);
    
    /**
     * Defines what happens when an {@link Actor}
     * gives a gift to this entity.
     * 
     * @param actor the actor offering the gift (gifter)
     * @param map the game map on which the gifting occurs
     * @param gift the gift given to this entity
     * @return a message saying what happened when the gift was offered
     */
    String receiveGift(Actor actor, GameMap map, Item gift);
}
