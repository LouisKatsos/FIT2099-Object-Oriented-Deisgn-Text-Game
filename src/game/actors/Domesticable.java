package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

import game.actions.behaviours.FollowBehaviour;
import game.actions.behaviours.WanderBehaviour;
import game.actions.GiftAction;
import game.actors.NPC;
import game.actors.Status;
import game.actors.turnplayers.TurnPlayer;
import game.capabilities.Ability;
import game.capabilities.Affectionate;
import game.capabilities.Follower;
import game.capabilities.GiftType;
import game.displays.TextInput;

import java.util.Scanner;
import java.util.Map;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/**
 * An abstract class for creatures that can be
 * domesticated.
 *
 * Created by:
 * @author Oksana Bednina
 * Modified by:
 * @author Anthony Wilson
 */
public abstract class Domesticable extends NPC implements Affectionate, Follower {

    /**
     * A map storing the affection score for any
     * Actor that interacts with this creature.
     */
    private final Map<Actor, Integer> affection = new HashMap<>();
    
    /**
     * The Actor that this Domesticable is tamed by and follows around
     */
    private Actor master = null;
    
    /**
     * Name given to this actor when it is domesticated
     */
    private String petName = null;
    
    /**
     * List of Item capabilities that make an acceptable gift
     */
    private final List<Enum<?>> acceptableGifts;
    
    /**
     * Constructor for a Domesticable.
     *
     * @param name        the primary name of the Domesticable
     * @param displayChar the character which will represent the Domesticable in the display
     * @param hitPoints   the Domesticable's starting hitpoints
     * @param acceptableGifts a list of enum values (such as {@link GiftType}s) that the Domesticable will accept for gift types
     * @param turnPlayer  the {@link TurnPlayer} that this Domesticable uses to choose their behaviour
     */
    public Domesticable(String name, char displayChar, int hitPoints, List<Enum<?>> acceptableGifts, TurnPlayer turnPlayer) {
        super(name, displayChar, hitPoints, turnPlayer);
        
        // Store acceptable gift types
        ArrayList<Enum<?>> allAcceptableGifts = new ArrayList<>(acceptableGifts);
        // Add universal gift to acceptable gift types
        allAcceptableGifts.add(GiftType.UNIVERSAL_POSITIVE);
        this.acceptableGifts = allAcceptableGifts;
    }

    /**
     * Domesticate a {@link Domesticable}, letting the player choose a name
     * for the pet, and adding a {@link FollowBehaviour} to follow
     * the taming actor.
     * 
     * @param actor The {@link Actor} that tames the {@link Domesticable}
     * @return A message declaring that the {@link Domesticable} has been tamed
     */
    public String domesticate(Actor actor) {
        this.master = actor;
        
        // Use a TextInput to get the pet's name from the user
        TextInput input = new TextInput(new Display());
        this.petName = input.readString("Enter your new pet's name: ");
        
        // Prioritise following the taming actor
        this.addBehaviour(0, new FollowBehaviour(this));

        // Add the DOMESTICATED status
        this.addCapability(Status.DOMESTICATED);

        return this.petName + " has been domesticated.";
    }

    /**
     * {@inheritDoc}
     * {@link Domesticable}s return the current score for the given
     * {@link Actor}, or 0 if they haven't interacted previously.
     * 
     * @param actor {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public int getAffectionScore(Actor actor) {
        if(affection.containsKey(actor)){
            return affection.get(actor);
        } else {
            return 0;
        }
    }
    
    /**
     * {@inheritDoc}
     * {@link Domesticable}s increase the score for the given
     * {@link Actor} by 1 point, and check if they have reached
     * the domestication threshold.
     * 
     * @param actor {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public String increaseAffection(Actor actor) {
        affection.put(actor, getAffectionScore(actor) + 1);
        
        // Check if the Domesticable has just been domesticated and does NOT already have a master
        if(isDomesticated(actor) && this.master == null) {
            return this.domesticate(actor);
        }
        
        return actor + " improves their favour with " + this + ".";
    }
    
    /**
     * {@inheritDoc}
     * {@link Domesticable}s decrease the score for the given
     * {@link Actor} by 1 point.
     * 
     * @param actor {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public String decreaseAffection(Actor actor) {
        affection.put(actor, getAffectionScore(actor) - 1);
        return this + " doesn't like " + actor + " as much.";
        
        // Possible extension: this method can be overridden to
        // re-wild an NPC if affection reduces too much.
    }
    
    /**
     * {@inheritDoc}
     * {@link Domesticable}s check if the gift is an acceptable
     * type, they accordingly take the gift from the gifter (or not),
     * add it to their inventory, and increase their affection
     * towards the gifter.
     * 
     * @param actor {@inheritDoc}
     * @param map {@inheritDoc}
     * @param gift {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public String receiveGift(Actor actor, GameMap map, Item gift) {
        // Refuse the gift and reduce affection if it is garbage
        if (gift.hasCapability(GiftType.GARBAGE)) {
            String message = this.decreaseAffection(actor);
            return this + " doesn't want garbage!\n" + message;
        }
        // Accept the gift if is of an acceptable type
        for (Enum<?> giftCapability : this.acceptableGifts) {
            if (gift.hasCapability(giftCapability)) {
                actor.removeItemFromInventory(gift);
                this.addItemToInventory(gift);
                String message = this.increaseAffection(actor);
                return this + " accepted the " + gift + ".\n" + message;
            }
        }
        // Otherwise, reject the gift
        return this + " didn't want " + gift + ".";
    }
    
    /**
     * Determine whether the conditions for
     * domestication have been reached.
     * 
     * @param actor The actor who is attempting to domesticate this creature.
     * @return True if the conditions have been met; false otherwise.
     */
    public abstract boolean isDomesticated(Actor actor);
    
    /**
     * {@inheritDoc}
     * Domesticated creatures always follow the
     * {@link Actor} that domesticates them.
     * 
     * @param gameMap {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public Actor searchTarget(GameMap gameMap) {
        return this.master;
    }
    
    /**
     * {@inheritDoc}
     * {@link Domesticable}s can be given gifts to tame them,
     * so generate a {@link GiftAction} if the conditions are right.
     * 
     * @param otherActor {@inheritDoc}
     * @param direction {@inheritDoc}
     * @param map {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        // Add the gift action to let other actors give items to this creature to gain affection
        if (otherActor.hasCapability(Ability.GIFT)) {
            for(Item item : otherActor.getItemInventory()){
                actions.add(new GiftAction(item, this));
            }
        }

        return actions;
    }
    
    /**
     * A method for returning the string representation of a
     * Domesticable actor.
     * It displays the actor's name or pet-name and its
     * current / maximum hit points.
     * 
     * @return String representation of the domesticable.
     */
    @Override
    public String toString() {
        String name = this.petName == null ? this.name : this.petName;
        return name + " (" +
                this.getAttribute(BaseActorAttributes.HEALTH) + "/" +
                this.getAttributeMaximum(BaseActorAttributes.HEALTH) +
                ")";
    }
}
