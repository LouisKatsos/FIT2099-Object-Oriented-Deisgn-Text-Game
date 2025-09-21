package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.CureAction;
import game.actions.Cureable;
import game.capabilities.Ability;

/**
 * A class representing a blight covering the ground of the valley.
 *
 * @author Adrian Kristanto
 * Modified by:
 * @author Lucas Chan
 */
public class Blight extends Ground implements Cureable {

    /**
     * Constructor.
     */
    public Blight() {
        super('x', "Blight");
        this.addCapability(GroundCapabilities.CURSED);
    }

    @Override
    public String cure(Actor actor, GameMap map, Location location, String direction) {
        location.setGround(new Soil());
        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, 50);
        return String.format("%s at %s was cured", this, direction);
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();

        if (actor.hasCapability(Ability.CURE)) {
            if (actor.hasAttribute(BaseActorAttributes.STAMINA) && actor.getAttribute(BaseActorAttributes.STAMINA) >= 50) {
                actions.add(new CureAction(this, location, direction));
            }
        }

        return actions;
    }
}
