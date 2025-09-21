package game.grounds.crops;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.List;

/**
 * Class representing a Bloodrose crop
 *
 * @author Lucas Chan
 */
public class Bloodrose extends Crop {

    private Display display = new Display();

    /**
     * Constructor.
     */
    public Bloodrose() {
        super('w', "Bloodrose");
    }

    @Override
    public int getPlantStamina() {
        return 75;
    }

    @Override
    public String plantEffect(GameMap map, Actor actor) {
        String result = String.format("%nBloodrose sapped %s's health", actor);
        this.setCropState(CropState.BLOOMED);
        actor.hurt(5);
        if (!actor.isConscious()) {
            result += '\n' + actor.unconscious(map);
        }
        return result;
    }

    @Override
    public void tick(Location location) {
        if (this.getCropState() != CropState.BLOOMED) {
            return;
        }

        List<Location> surroundings = new ArrayList<>();
        surroundings.add(location);
        for (Exit exit : location.getExits()) {
            surroundings.add(exit.getDestination());
        }

        for (Location surrounding : surroundings) {
            if (surrounding.containsAnActor()) {
                this.display.println(String.format("Bloodrose sapped %s's health", surrounding.getActor()));
                surrounding.getActor().hurt(10);
                if (!surrounding.getActor().isConscious()) {
                    this.display.println(surrounding.getActor().unconscious(surrounding.map()));
                }
            }
        }
    }
}
