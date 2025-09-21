package game.grounds.crops;

import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

import game.capabilities.GiftType;
import game.effects.HurtEffect;
import game.grounds.liquids.Liquid;
import game.items.Fruit;

import java.util.Arrays;

/**
 * Class which represents a Blood Orange Tree.
 * It is a type of Crop that can produce Blood Oranges.
 * 
 * @author Louis Katsos
 */
public class BloodOrangeTree extends ProducingCrop {

    /**
     * Constructor for a blood orange tree, defining acceptable liquids
     * and a {@link ProducingFactory} for each type of produce.
     */
    public BloodOrangeTree() {
        super(
            'q',
            "Blood Orange Tree",
            4,
            Arrays.asList(
                Liquid.HAS_WATER,
                Liquid.HAS_BLOOD
            )
        );
    }

    /**
     * {@inheritDoc}
     * Blood orange trees produce a blood orange {@link Fruit}.
     * 
     * @param location {@inheritDoc}
     * @return {@inheritDoc}
     */
    public String produce(Location location) {
        String superMsg = super.produce(location);
        // Produce the item
        return superMsg + "\n" + BLOOD_ORANGE_FACTORY.createProduce(location);
    }
    
    /**
     * Factory for producing blood orange {@link Fruit}s.
     */
    public static final ProducingFactory BLOOD_ORANGE_FACTORY = new ProducingFactory() {
        /**
         * {@inheritDoc}
         * The blood orange factory creates a new blood orange {@link Fruit}
         * and adds it to the map.
         * 
         * @param location {@inheritDoc}
         * @return {@inheritDoc}
         */
        @Override
        public String createProduce(Location location) {
            Item produce = new Fruit("Blood Orange", Arrays.asList(new HurtEffect(10)));
            // Blood oranges make good dog treats!
            produce.addCapability(GiftType.DOG_TREAT);
            
            location.addItem(produce);
            return "Added " + produce + " to " + location + ".";
        }
    };
}
