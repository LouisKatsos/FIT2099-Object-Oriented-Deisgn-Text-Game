package game.weapons;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

/**
 * BaseAttack class extending abstract IntrinsicWeapon.
 *
 * @author Vincent Ngo
 */
public class BaseAttack extends IntrinsicWeapon {

    /**
     * Constructor for BaseAttack.
     *
     * @param damage the amount of damage this attack deals
     * @param hitRate the probability to hit the target
     */
    public BaseAttack(int damage, int hitRate) {
        super(damage, "attacks", hitRate);
    }
}
