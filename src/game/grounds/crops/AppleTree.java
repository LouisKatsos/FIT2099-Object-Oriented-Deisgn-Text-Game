package game.grounds.crops;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

import game.effects.HealEffect;
import game.grounds.liquids.Liquid;
import game.items.Fruit;

import java.util.Arrays;

/**
 * Class which represents an Apple Tree.
 * It is a type of Crop that can produce Apples.
 * 
 * @author Louis Katsos
 */
public class AppleTree extends ProducingCrop {

    /**
     * Constructor for an apple tree, defining acceptable liquids
     * and a {@link ProducingFactory} for each type of produce.
     */
    public AppleTree() {
        super(
            'P',
            "Apple Tree",
            3,
            Arrays.asList(
                Liquid.HAS_WATER
            )
        );
    }

    /**
     * {@inheritDoc}
     * Apple trees produce an apple {@link Fruit}.
     * 
     * @param location {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public String produce(Location location) {
        String superMsg = super.produce(location);
        // Produce the item
        return superMsg + "\n" + APPLE_FACTORY.createProduce(location);
    }
    
    /**
     * Factory for producing apple {@link Fruit}s.
     */
    public static final ProducingFactory APPLE_FACTORY = new ProducingFactory() {
        /**
         * {@inheritDoc}
         * The apple factory creates a new apple {@link Fruit}
         * and adds it to the map.
         *
         * @param location {@inheritDoc}
         * @return {@inheritDoc}
         */
        @Override
        public String createProduce(Location location) {
            Item produce = new Fruit("Apple", Arrays.asList(new HealEffect(10)));
            location.addItem(produce);
            return "Added " + produce + " to " + location + ".";
        }
    };
}

