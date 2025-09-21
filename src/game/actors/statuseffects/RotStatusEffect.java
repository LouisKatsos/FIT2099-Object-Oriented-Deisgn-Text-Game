package game.actors.statuseffects;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.StatusEffect;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.GameActorAttributes;

/**
 * Class representing the Rot status effect from the "Crimson Rot"
 *
 * @author Lucas Chan
 */
public class RotStatusEffect extends StatusEffect {

    private Display display = new Display();

    /**
     * Constructor.
     */
    public RotStatusEffect() {
        super("Rot");
    }

    @Override
    public void tick(Location location, Actor actor) {
        actor.modifyAttribute(GameActorAttributes.ROT_TIMER, ActorAttributeOperations.DECREASE, 1);
        if (actor.getAttribute(GameActorAttributes.ROT_TIMER) <= 0) {
            actor.unconscious(location.map());
            this.display.println(String.format("%s decayed due to the Crimson Rot", actor));
        }
    }
}
