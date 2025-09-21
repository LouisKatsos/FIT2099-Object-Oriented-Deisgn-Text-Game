package game.grounds.crops;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;

import game.actors.GoldenBeetle;
import game.actors.turnplayers.PriorityTurnPlayer;
import game.effects.HealEffect;
import game.grounds.liquids.Liquid;
import game.items.Egg;
import game.items.Fruit;
import game.weapons.Broadsword;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * Class which represents a Mystic Tree.
 * It is a type of Crop that can produce unusual things.
 * 
 * @author Louis Katsos
 * @author Anthony Wilson
 */
public class MysticTree extends ProducingCrop {

    /**
     * A list of factories for producing things
     */
    private final List<ProducingFactory> factories;

    /**
     * Constructor for a mystic tree, defining acceptable liquids
     * and a {@link ProducingFactory} for each type of produce.
     */
    public MysticTree() {
        super(
            '&',
            "Mystic Tree",
            10,
            Arrays.asList(
                Liquid.HAS_WATER,
                Liquid.HAS_BLOOD
            )
        );
        
        // Add factories to the list
        this.factories = Arrays.asList(
            this.GOLDEN_APPLE_FACTORY,
            this.GOLDEN_BEETLE_FACTORY,
            this.BROADSWORD_FACTORY
        );
    }

    /**
     * {@inheritDoc}
     * Mystic trees choose a random thing from their list to produce.
     * 
     * @param location {@inheritDoc}
     * @return a message informing the user whether the crop produced
     */
    @Override
    public String produce(Location location){
        String superMsg = super.produce(location);
        if (!factories.isEmpty()) {
            Random rand = new Random();
            ProducingFactory randomFactory = factories.get(rand.nextInt(factories.size()));
            return superMsg + "\n" + randomFactory.createProduce(location);
        }
        return this + " couldn't produce anything.";
    }
    
    /**
     * Factory for producing apple {@link Fruit}s.
     */
    public static final ProducingFactory GOLDEN_APPLE_FACTORY = new ProducingFactory() {
        /**
         * {@inheritDoc}
         * The Golden Apple factory creates a new {@link Fruit}
         * and adds it to the map.
         * The Golden Apple heals double the amount of health
         * as the regular Apple.
         *
         * @param location {@inheritDoc}
         * @return {@inheritDoc}
         */
        @Override
        public String createProduce(Location location) {
            Item produce = new Fruit("Golden Apple", Arrays.asList(new HealEffect(20)));
            location.addItem(produce);
            return "Added " + produce + " to " + location + ".";
        }
    };
    
    /**
     * Factory for producing {@link GoldenBeetle}s.
     */
    public static final ProducingFactory GOLDEN_BEETLE_FACTORY = new ProducingFactory() {
        /**
         * {@inheritDoc}
         * The golden beetle factory creates a new {@link GoldenBeetle}
         * and adds it to the map.
         * 
         * @param location {@inheritDoc}
         * @return {@inheritDoc}
         */
        @Override
        public String createProduce(Location location) {
            GoldenBeetle beetle = new GoldenBeetle(new PriorityTurnPlayer());
            
            // Add the beetle to an adjacent location on the map (if available)
            for (Exit exit : location.getExits()) {
                Location nearby = exit.getDestination();
                if (!nearby.containsAnActor() && nearby.canActorEnter(beetle)) {
                    nearby.addActor(beetle);
                    return "Added " + beetle + " to " + location + ".";
                }
            }
            return "Could not produce a " + beetle + ".";
        }
    };
    
    /**
     * Factory for producing {@link Broadsword}s.
     */
    public static final ProducingFactory BROADSWORD_FACTORY = new ProducingFactory() {
        /**
         * {@inheritDoc}
         * The Broadsword factory creates a new {@link Broadsword}
         * and adds it to the map.
         * 
         * @param location {@inheritDoc}
         * @return {@inheritDoc}
         */
        @Override
        public String createProduce(Location location) {
            Item produce = new Broadsword();
            location.addItem(produce);
            return "Added " + produce + " to " + location + ".";
        }
    };
}


