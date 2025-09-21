package game.actors;

import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;

/**
 * Enum Class used to represent Actor Attributes not in {@link BaseActorAttributes}
 *
 * Created by:
 * @author Lucas Chan
 * Modified by:
 * @author Vincent Ngo
 */
public enum GameActorAttributes {
    /**
     * Track how many more turns an actor has left to live,
     * due to the Crimson Rot.
     * @see game.actors.statuseffects.RotStatusEffect
     */
    ROT_TIMER,
    
    /**
     * Track how many turns until an EggCapable lays an Egg.
     * @see game.actors.statuseffects.EggStatusEffect
     */
    EGG_TIMER,

    /**
     * Represents the attack power of an actor. This value can change dynamically
     * during gameplay to reflect buffs, debuffs, or other effects.
     */
    ATTACK_POWER
}
