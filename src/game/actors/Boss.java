package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.actions.behaviours.HostileBehaviour;
import game.actors.NPC;
import game.actors.turnplayers.TurnPlayer;
import game.capabilities.Hostile;

/**
 * Abstract class representing Boss in the game.
 * Bosses are given a hostile behaviour by default.
 *
 * @author Vincent Ngo
 */
public abstract class Boss extends NPC implements Hostile {

    /**
     * Constructor for Boss.
     *
     * @param name         name of the boss
     * @param displayChar  character to display the boss on the map
     * @param hitPoints    initial hitPoints of the boss
     * @param turnPlayer   the {@link TurnPlayer} that Boss uses to choose their behaviour
     * @param weapon       intrinsic weapon the boss uses
     */
    public Boss(String name, char displayChar, int hitPoints, TurnPlayer turnPlayer, IntrinsicWeapon weapon) {
        super(name, displayChar, hitPoints, turnPlayer);
        this.setIntrinsicWeapon(weapon);
        this.addBehaviour(0, new HostileBehaviour(this));
    }

    /**
     * Determines whether boss can attack the target.
     *
     * @param target the actor to possibly get attacked
     * @return true if the target is conscious, false otherwise
     */
    public boolean canAttack(Actor target) {
        return target.isConscious();
    }

    /**
     * Returns a string representation of the boss including their HP.
     *
     * @return a string with the boss's name and HP
     */
    public String toString() {
        return String.format("%s, HP: (%d/%d)",
                this.name,
                this.getAttribute(BaseActorAttributes.HEALTH),
                this.getAttributeMaximum(BaseActorAttributes.HEALTH));
    }
}
