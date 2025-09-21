package game.capabilities;

import edu.monash.fit2099.engine.positions.Location;

/**
 * An interface representing the capability of
 * an actor to produce an egg as its offspring.
 * 
 * Created by:
 * @author Vincent Ngo
 */
public interface EggCapable extends OffspringCapable {

    /**
     * Returns a {@link Hatchable} actor that represents
     * the result of hatching at the specified location.
     * 
     * @param location The location where the hatched actor will appear.
     * @return A {@link Hatchable} instance that has been hatched at the given location.
     */
    Hatchable getHatchedActor(Location location);
}
