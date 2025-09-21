package game.grounds.crops;

import edu.monash.fit2099.engine.positions.Location;

/**
 * A factory for generating the produce created
 * by a {@link game.grounds.crops.ProducingCrop}.
 * 
 * @author Louis Katsos
 * @author Anthony Wilson
 */
public interface ProducingFactory {
    /**
     * Create the produce.
     * 
     * @param location the location to place the produce
     * @return a message informing the user the produce was created
     */
    public String createProduce(Location location);
}
