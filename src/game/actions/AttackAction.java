package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.utils.Helper;

/**
 * Class representing an action to attack
 * Note that the attacker must have a weapon, e.g.,
 * an intrinsic weapon or a weapon item.
 * Otherwise, the execute method will throw an error.
 * 
 * This code was taken from the AttackAction demo code.
 * @see edu.monash.fit2099.demo.huntsman.AttackAction
 *
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 * @author Lucas Chan
 */
public class AttackAction extends Action {

    /**
     * The Actor that is to be attacked
     */
    private Actor target;

    /**
     * The direction of incoming attack.
     */
    private String direction;

    /**
     * Weapon used for the attack.
     */
    private Weapon weapon;

    /**
     * The GameMap the target is on.
     */
    private GameMap map;

    /**
     * Constructor.
     *
     * @param target the Actor to attack
     * @param direction the direction where the attack should be performed (only used for display purposes)
     * @param weapon the weapon used for attacking
     */
    public AttackAction(Actor target, String direction, Weapon weapon) {
        this.target = target;
        this.direction = direction;
        this.weapon = weapon;
    }

    /**
     * Constructor with intrinsic weapon as default
     *
     * @param target the actor to attack
     * @param direction the direction where the attack should be performed (only used for display purposes)
     */
    public AttackAction(Actor target, String direction) {
        this.target = target;
        this.direction = direction;
    }

    /**
     * Constructor which takes in no direction
     *
     * @param target the actor to attack
     * @param weapon the weapon used for attacking
     * @param map    the map where the attack occurs
     */
    public AttackAction(Actor target, Weapon weapon, GameMap map) {
        this.target = target;
        this.weapon = weapon;
        this.map = map;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        if (weapon == null) {
            weapon = actor.getIntrinsicWeapon();
        }

        String result = weapon.attack(actor, target, map);
        if (!target.isConscious()) {
            result += "\n" + target.unconscious(actor, map);
        }

        return result;
    }

    @Override
    public String menuDescription(Actor actor) {
        return String.format(
                "%s attacks %s at %s with %s",
                actor,
                this.target,
                direction != null ? direction : Helper.getDirection(actor, target, map),
                weapon != null ? weapon : actor.getIntrinsicWeapon()
        );
    }
}

