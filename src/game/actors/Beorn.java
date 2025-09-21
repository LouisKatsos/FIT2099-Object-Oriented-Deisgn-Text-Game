package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;

import game.actions.ListenAction;
import game.actions.Listenable;
import game.actions.behaviours.WanderBehaviour;
import game.actors.turnplayers.PriorityTurnPlayer;
import game.actors.turnplayers.TurnPlayer;
import game.capabilities.SellableFactory;

import java.util.ArrayList;

/**
 * A class representing Beastmaster Beorn, the pet seller.
 *
 * @author Anthony Wilson
 */
public class Beorn extends Merchant implements Listenable {

    /**
     * Constructor for Beastmaster Beorn.
     * Defines his name, display icon, and HP.
     * Adds a behaviour to wander, and a factory to create {@link Dog}s.
     * 
     * @param turnPlayer the {@link TurnPlayer} that Beorn uses to choose their behaviour
     */
    public Beorn(TurnPlayer turnPlayer) {
        super("Beastmaster Beorn", 'B', 200, turnPlayer);
        
        this.addBehaviour(0, new WanderBehaviour());
        
        this.addSellableFactory(DOG_FACTORY);
    }

    /**
     * {@inheritDoc}
     * Beorn has a default monologue, and a special monologue
     * if the interacting actor is below 50HP.
     *
     * @param otherActor the actor interacting with Beorn
     * @param map {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public ArrayList<String> allowableMonologues(Actor otherActor, GameMap map) {
        ArrayList<String> monologues = new ArrayList<>();

        // Add a special monologue of the interacting actor has 50HP or less.
        if (otherActor.hasAttribute(BaseActorAttributes.HEALTH) && otherActor.getAttribute(BaseActorAttributes.HEALTH) <= 50) {
            monologues.add("Had a run-in with a brute, did you? Mind yourself, even my friendliest beasts have a taste for blood.");
        }

        monologues.add("Many beasts wander this valley, some will try to kill you, others may kill for you.");

        return monologues;
    }

    /**
     * {@inheritDoc}
     * Beorn can be listened to, hence a {@link ListenAction}
     * is generated.
     *
     * @param otherActor the actor interacting with Beorn
     * @param direction the direction of Beorn relative to the actor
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

    /**
     * Factory method for creating a Dog instance with a purchase effect.
     */
    public static SellableFactory<Dog> DOG_FACTORY = new SellableFactory<>() {

        /**
         * Returns the price of the Dog produced by this factory.
         *
         * @return the rune cost of the Dog
         */
        @Override
        public int getPrice() {
            return 500;
        }

        /**
         * Applies any merchant-specific effects that occur when a buyer purchases the Dog.
         * Buying a Dog from Beorn causes the purchaser to take 15 damage.
         *
         * @param otherActor the actor buying the Dog
         * @param merchant the merchant selling the Dog
         * @param map the current game map
         */
        @Override
        public void buyEffects(Actor otherActor, Merchant merchant, GameMap map) {
            otherActor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.DECREASE, 15);
        }

        /**
         * Creates a new instance of a Dog.
         *
         * @return a new Dog
         */
        @Override
        public Dog createSellable() {
            return new Dog(new PriorityTurnPlayer());
        }

        /**
         * Returns the string representation of the Dog being sold.
         *
         * @return a string describing the Dog
         */
        @Override
        public String toString() {
            return "Dog";
        }
    };
}
