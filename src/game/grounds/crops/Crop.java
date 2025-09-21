package game.grounds.crops;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * Class which represents a Crop
 *
 * @author Lucas Chan
 */
public abstract class Crop extends Ground {

    /**
     * Store the current growth state of the crop
     */
    private Enum<?> cropState;

    /**
     * Constructor.
     *
     * @param displayChar   the character which will represent the Crop in the display
     * @param name          the name of the Crop
     */
    public Crop(char displayChar, String name) {
        super(displayChar, name);
        this.cropState = CropState.UNPLANTED;
    }

    /**
     * Changes the cropState of the Crop
     *
     * @param status the cropState to change to
     */
    public void setCropState(Enum<?> status) {
        this.cropState = status;
    }

    /**
     * Gets the cropState of the Crop
     *
     * @return the cropState of the Crop
     */
    public Enum<?> getCropState() {
        return this.cropState;
    }

    /**
     * Gets the amount of stamina required to plant the Crop
     *
     * @return the amount of stamina required to plant the Crop
     */
    public int getPlantStamina() {
        return 0;
    }

    /**
     * The effect of planting the crop.
     *
     * @param map   the GameMap which the Crop is being planted on
     * @param actor the Actor planting the Crop
     * @return      a String to be displayed
     */
    public String plantEffect(GameMap map, Actor actor) {
        return "";
    }
}
