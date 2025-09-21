package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.PlantAction;
import game.grounds.GroundCapabilities;
import game.grounds.crops.Crop;

/**
 * A class representing a Seed item
 *
 * @author Lucas Chan
 */
public class Seed extends Item {

    private Crop crop;

    /**
     * Constructor.
     *
     * @param crop the Crop which the Seed will grow into when planted.
     */
    public Seed(Crop crop) {
        super(
                String.format("%s seed", crop),
                '*',
                true
        );
        this.crop = crop;
    }

    /**
     * Plant the seed
     *
     * @param actor the Actor planting the seed
     * @param map the Map the Actor is on
     * @return a String to be displayed
     */
    public String plant(Actor actor, GameMap map) {
        map.locationOf(actor).setGround(this.crop);
        actor.removeItemFromInventory(this);
        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, this.crop.getPlantStamina());
        return String.format("%s plants %s%s", actor, this, this.crop.plantEffect(map, actor));
    }

    @Override
    public String toString() {
        return String.format("%s seed", this.crop);
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);

        if (owner.hasAttribute(BaseActorAttributes.STAMINA) && owner.getAttribute(BaseActorAttributes.STAMINA) < this.crop.getPlantStamina()) {
            return actions;
        }

        if (map.locationOf(owner).getGround().hasCapability(GroundCapabilities.PLANTABLE)) {
            actions.add(new PlantAction(this));
        }

        return actions;
    }
}
