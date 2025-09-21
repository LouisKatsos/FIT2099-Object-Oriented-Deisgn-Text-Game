package game.weapons;

import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

/**
 * Class representing an intrinsic weapon called a hoof.
 * This intrinsic weapon deals 35 damage points with a 50% chance
 * to hit the target.
 * 
 * @author Oksana Bednina
 */
public class Hoof extends IntrinsicWeapon {
    /**
     * Constructor for the Hoof weapon.
     * Defines damage, verb, and hitrate.
     */
    public Hoof() {
        super(35, "hits", 50);
    }

    @Override
    public String toString() {
        return "Hoof";
    }
}
