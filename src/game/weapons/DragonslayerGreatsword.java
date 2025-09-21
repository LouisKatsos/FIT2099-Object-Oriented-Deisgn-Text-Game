package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.GiftType;
import game.capabilities.Sellable;

/**
 * Class representing a DragonslayerGreatsword weapon item.
 * When used to attack other actors, this weapon item deals 70 damage per
 * strike, with a 75% chance to hit the target.
 * 
 * This is a universally liked gift, due to its power.
 *
 * @author Oksana Bednina
 */
public class DragonslayerGreatsword extends WeaponItem implements Sellable {

    /**
     * Constructor.
     */
    public DragonslayerGreatsword() {
        super("Dragonslayer Greatsword", 'D', 70, "strike", 75);
        this.addCapability(GiftType.UNIVERSAL_POSITIVE);
    }

    /**
     * Allows the specified buyer to buy the DragonslayerGreatsword, implementing classes define
     * what happens when the DragonslayerGreatsword is bought.
     *
     * @param buyer the actor buying the DragonslayerGreatsword
     */
    @Override
    public void buy(Actor buyer, GameMap map) {
        buyer.addItemToInventory(this);
        buyer.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 15);
    }
}
