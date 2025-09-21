package game.grounds.crops;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Ability;
import game.grounds.GroundCapabilities;
import game.grounds.Soil;

import java.util.ArrayList;
import java.util.List;

/**
 * Class representing an Inheritree crop.
 *
 * @author Lucas Chan
 */
public class Inheritree extends Crop {

    private Display display = new Display();

    /**
     * Constructor.
     */
    public Inheritree() {
        super('t', "Inheritree");
        this.addCapability(Ability.BLESSED);
    }

    @Override
    public int getPlantStamina() {
        return 25;
    }

    @Override
    public String plantEffect(GameMap map, Actor actor) {
        this.setCropState(CropState.BLOOMED);

        Location here = map.locationOf(actor);
        for (Exit exit : here.getExits()) {
            if (exit.getDestination().getGround().hasCapability(GroundCapabilities.CURSED)) {
                exit.getDestination().setGround(new Soil());
            }
        }
        return "\nInheritree cured the surrounding ground";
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
                this.display.println(String.format("Inheritree healed %s", surrounding.getActor()));
                surrounding.getActor().heal(5);
                if (surrounding.getActor().hasAttribute(BaseActorAttributes.STAMINA)) {
                    this.display.println(String.format("Inheritree restored %s's stamina", surrounding.getActor()));
                    surrounding.getActor().modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 5);
                }
            }
        }
    }
}
