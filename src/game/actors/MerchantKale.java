package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ListenAction;
import game.actions.Listenable;
import game.actors.turnplayers.TurnPlayer;
import game.actions.behaviours.WanderBehaviour;
import game.capabilities.SellableFactory;
import game.grounds.GroundCapabilities;
import game.weapons.Broadsword;
import game.weapons.DragonslayerGreatsword;

import java.util.ArrayList;

/**
 * A class representing Merchant Kale.
 *
 * @author Lucas Chan
 * Modified by:
 * @author Oksana Bednina
 */
public class MerchantKale extends Merchant implements Listenable {

    /**
     * Constructor for {@link MerchantKale}.
     * Adds initial behaviour and adds {@link SellableFactory}s.
     * 
     * @param turnPlayer the {@link TurnPlayer} that Kale uses to choose their behaviour
     */
    public MerchantKale(TurnPlayer turnPlayer) {
        super("Merchant Kale", 'k', 200, turnPlayer);
        this.addBehaviour(0, new WanderBehaviour());

        this.addSellableFactory(BROADSWORD_FACTORY);
        this.addSellableFactory(DRAGONSLAYERGREATSWORD_FACTORY);
    }

    /**
     * Returns different monologues for Merchant Kale to say depending on the state of the actor or surroundings.
     *
     * @param otherActor the actor interacting with Kale
     * @param map the game map
     * @return a list of possible monologue strings
     */
    @Override
    public ArrayList<String> allowableMonologues(Actor otherActor, GameMap map) {
        ArrayList<String> monologues = new ArrayList<>();

        if (otherActor.getBalance() < 500) {
            monologues.add("Ah, hard times, I see. Keep your head low and your blade sharp");
        }

        if (otherActor.getItemInventory().isEmpty()) {
            monologues.add("Not a scrap to your name? Even a farmer should carry a trinket or two.");
        }

        if (map.locationOf(this).getGround().hasCapability(GroundCapabilities.CURSED)) {
            monologues.add("Rest by the flame when you can, friend. These lands will wear you thin.");
        } else {
            for (Exit exit : map.locationOf(this).getExits()) {
                if (exit.getDestination().getGround().hasCapability(GroundCapabilities.CURSED)) monologues.add("Rest by the flame when you can, friend. These lands will wear you thin.");
            }
        }

        monologues.add("A merchant’s life is a lonely one. But the roads… they whisper secrets to those who listen.");

        return monologues;
    }

    /**
     * Returns the list of actions available to another actor when interacting with Merchant Kale.
     *
     * @param otherActor the actor interacting with Kale
     * @param direction the direction of Kale relative to the actor
     * @param map the game map
     * @return a list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.CAN_LISTEN)) {
            ArrayList<String> monologues = this.allowableMonologues(otherActor, map);
            if (!monologues.isEmpty()) {
                actions.add(new ListenAction(this, monologues, direction));
            }
        }

        return actions;
    }

    /**
     * Factory method for creating a Broadsword instance with a purchase effect.
     */
    public static SellableFactory<Broadsword> BROADSWORD_FACTORY = new SellableFactory<>() {

        /**
         * Returns the price of the Broadsword produced by this factory.
         *
         * @return the rune cost of the Broadsword
         */
        @Override
        public int getPrice() {
            return 150;
        }

        /**
         * Applies any merchant-specific effects that occur when a buyer purchases the Broadsword.
         *
         * @param otherActor the actor buying the Broadsword
         * @param merchant the merchant selling the Broadsword
         * @param map the current game map
         */
        @Override
        public void buyEffects(Actor otherActor, Merchant merchant, GameMap map) {
            otherActor.modifyAttributeMaximum(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 30);
        }

        /**
         * Creates a new instance of Broadsword.
         *
         * @return a new Broadsword
         */
        @Override
        public Broadsword createSellable() {
            return new Broadsword();
        }

        /**
         * Returns the string representation of the Broadsword being sold.
         *
         * @return a string describing the Broadsword
         */
        @Override
        public String toString() {
            return "Broadsword";
        }
    };

    /**
     * Factory method for creating a DragonslayerGreatsword instance with a purchase effect.
     */
    public static SellableFactory<DragonslayerGreatsword> DRAGONSLAYERGREATSWORD_FACTORY = new SellableFactory<>() {

        /**
         * Returns the price of the DragonslayerGreatsword produced by this factory.
         *
         * @return the rune cost of the DragonslayerGreatsword
         */
        @Override
        public int getPrice() {
            return 1700;
        }

        /**
         * Applies any merchant-specific effects that occur when a buyer purchases the DragonslayerGreatsword.
         *
         * @param otherActor the actor buying the DragonslayerGreatsword
         * @param merchant the merchant selling the DragonslayerGreatsword
         * @param map the current game map
         */
        @Override
        public void buyEffects(Actor otherActor, Merchant merchant, GameMap map) {
            otherActor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 20);
        }

        /**
         * Creates a new instance of DragonslayerGreatsword.
         *
         * @return a new DragonslayerGreatsword
         */
        @Override
        public DragonslayerGreatsword createSellable() {
            return new DragonslayerGreatsword();
        }

        /**
         * Returns the string representation of the DragonslayerGreatsword being sold.
         *
         * @return a string describing the DragonslayerGreatsword
         */
        @Override
        public String toString() {
            return "Dragonslayer Greatsword";
        }
    };

}
