package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ListenAction;
import game.actions.Listenable;
import game.actors.turnplayers.PriorityTurnPlayer;
import game.actors.turnplayers.TurnPlayer;
import game.actions.behaviours.WanderBehaviour;
import game.capabilities.SellableFactory;
import game.weapons.Broadsword;
import game.weapons.DragonslayerGreatsword;
import game.weapons.Katana;

import java.util.ArrayList;


/**
 * Class representing Sellen.
 *
 * @author Lucas Chan
 * Modified by:
 * @author Oksana Bednina
 */
public class Sellen extends Merchant implements Listenable {

    /**
     * Constructor for {@link Sellen}.
     * Adds initial behaviour and adds {@link SellableFactory}s.
     * 
     * @param turnPlayer the {@link TurnPlayer} that Sellen uses to choose their behaviour
     */
    public Sellen(TurnPlayer turnPlayer) {
        super("Sellen", 's', 150, turnPlayer);
        this.addBehaviour(0, new WanderBehaviour());

        this.addSellableFactory(BROADSWORD_FACTORY);
        this.addSellableFactory(DRAGONSLAYERGREATSWORD_FACTORY);
        this.addSellableFactory(KATANA_FACTORY);
    }

    /**
     * Returns a list of Sellen's monologues.
     *
     * @param otherActor the actor interacting with Sellen
     * @param map the game map
     * @return list of possible monologue strings
     */
    @Override
    public ArrayList<String> allowableMonologues(Actor otherActor, GameMap map) {
        ArrayList<String> monologues = new ArrayList<>();

        monologues.add("The academy casts out those it fears. Yet knowledge, like the stars, cannot be bound forever.");
        monologues.add("You sense it too, don’t you? The Glintstone hums, even now.");

        return monologues;
    }

    /**
     * Returns the list of actions available to another actor when interacting with Sellen.
     *
     * @param otherActor the actor interacting with Sellen
     * @param direction the direction of Sellen relative to the actor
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
            return 100;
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
            otherActor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 20);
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
            return 1500;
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
            GoldenBeetle goldenBeetle = new GoldenBeetle(new PriorityTurnPlayer());
            for (Exit exit : map.locationOf(otherActor).getExits()) {
                Location nearby = exit.getDestination();
                if (!nearby.containsAnActor() && nearby.canActorEnter(goldenBeetle)) {
                    nearby.addActor(goldenBeetle);
                    break;
                }
            }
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

    /**
     * Factory method for creating a Katana instance with a purchase effect.
     */
    public static SellableFactory<Katana> KATANA_FACTORY = new SellableFactory<>() {

        /**
         * Returns the price of the Katana produced by this factory.
         *
         * @return the rune cost of the Katana
         */
        @Override
        public int getPrice() {
            return 500;
        }

        /**
         * Applies any merchant-specific effects that occur when a buyer purchases the Katana.
         *
         * @param otherActor the actor buying the Katana
         * @param merchant the merchant selling the Katana
         * @param map the current game map
         */
        @Override
        public void buyEffects(Actor otherActor, Merchant merchant, GameMap map) {
            otherActor.heal(10);
            otherActor.modifyAttributeMaximum(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 20);
            OmenSheep omenSheep = new OmenSheep(new PriorityTurnPlayer());
            for (Exit exit : map.locationOf(merchant).getExits()) {
                Location nearby = exit.getDestination();
                if (!nearby.containsAnActor() && nearby.canActorEnter(omenSheep)) {
                    nearby.addActor(omenSheep);
                    break;
                }
            }
        }

        /**
         * Creates a new instance of Katana.
         *
         * @return a new Katana
         */
        @Override
        public Katana createSellable() {
            return new Katana();
        }

        /**
         * Returns the string representation of the Katana being sold.
         *
         * @return a string describing the Katana
         */
        @Override
        public String toString() {
            return "Katana";
        }
    };
}
