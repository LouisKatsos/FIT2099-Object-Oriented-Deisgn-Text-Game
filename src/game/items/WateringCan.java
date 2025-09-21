package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import game.actions.FillLiquidAction;
import game.actions.WaterAction;
import game.capabilities.Ability;
import game.capabilities.GiftType;
import game.capabilities.LiquidStorable;
import game.grounds.liquids.Liquid;

import java.util.ArrayList;
import java.util.List;

/**
 * Class for watering can: a {@link LiquidStorable} container that
 * can be used to move {@link Liquid}s around.
 * 
 * @author Louis Katsos
 */
public class WateringCan extends Item implements LiquidStorable {

    /**
     * Store a list of allowable liquids that the watering can can hold.
     */
    private final List<Liquid> allowableLiquidStates = new ArrayList<>();

    /**
     * Store the quantity of liquid within this watering can.
     */
    private float remainingLiquid = 0.0f;

    /**
     * Define how much liquid this watering can can hold
     */
    private final float MAXIMUM_CAPACITY = 100.0f;

    /**
     * Define how much liquid this watering can dispenses at a time
     */
    private final float POURING_AMOUNT = 20.0f;

    /**
     * Constructor for WateringCan, defining its name, icon,
     * the liquids it can hold, and its gifting quality.
     */
    public WateringCan() {
        super("Watering Can", 'U', true);
        
        // Allow the watering can to store water and blood
        allowableLiquidStates.add(Liquid.HAS_WATER);
        allowableLiquidStates.add(Liquid.HAS_BLOOD);
        
        // Nobody likes watering! This is a garbage gift.
        this.addCapability(GiftType.GARBAGE);
    }

    /**
     * {@inheritDoc}
     * The watering can allows its owner to collect a {@link Liquid}
     * from the ground with a {@link FillLiquidAction}, or water a
     * plant with that liquid via a {@link WaterAction}.
     * 
     * @param owner {@inheritDoc}
     * @param map {@inheritDoc}
     * @return {@inheritDoc}
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map){

        ActionList actions =  new ActionList();

        // Check Ground for liquid
        // NOTE: If an actor has a capability, the ground ALSO has that capability
        Location location = map.locationOf(owner);
        if (location.getGround().hasCapability(Ability.HAS_LIQUID)) {
            List<Liquid> liquids = location.getGround().findCapabilitiesByType(Liquid.class);
            for (Liquid liq : liquids) {
                if (allowableLiquidStates.contains(liq)) {
                    actions.add(new FillLiquidAction(liq, this));
                }
            }
        }

        // Check ground for plant and add a WaterAction for it.
        if (location.getGround().hasCapability(Ability.WATERABLE)&& remainingLiquid > 0){
            actions.add(new WaterAction(location.getGround(),this));
        }

        return actions;
    }

    /**
     * {@inheritDoc}
     * Filling a watering can adds its MAXIMUM_CAPACITY
     * worth of fluid into it and removes all previous
     * liquids that were inside.
     * 
     * @param liquid {@inheritDoc}
     */
    @Override
    public void fill(Enum<Liquid> liquid) {
        // Remove old liquid(s)
        removeAllLiquid();

        // Add 100 units of the new liquid
        this.addCapability(liquid);
        remainingLiquid = this.MAXIMUM_CAPACITY;
    }

    /**
     * {@inheritDoc}
     * A watering can pours out a constant
     * POURING_AMOUNT at a time.
     */
    @Override
    public void pour() {
        remainingLiquid -= this.POURING_AMOUNT;
        // If the fluid level drops below 0, set this watering can to be empty
        if (remainingLiquid <= 0) {
            remainingLiquid = 0;
            removeAllLiquid();
        }
    }

    /**
     * Remove all the liquids currently inside the watering can.
     */
    public void removeAllLiquid(){
        List<Liquid> CurrentLiquids = this.findCapabilitiesByType(Liquid.class);
        for (Liquid removedLiquid : CurrentLiquids){
            this.removeCapability(removedLiquid);
        }
    }

    /**
     * {@inheritDoc}
     * Watering cans simply return all liquids within.
     * 
     * @return {@inheritDoc}
     */
    @Override
    public List<Liquid> getLiquids() {
        return this.findCapabilitiesByType(Liquid.class);
    }

    @Override
    public String toString() {
        // Add the parent's string representation first
        String out = super.toString();
        
        // Add the current liquids and fluid level to the output (or EMPTY if empty)
        out += " (";
        boolean empty = true;
        for (Liquid liq : getLiquids()){
            // Add liquid name
            out += liq + ",";
            empty = false;
        }
        if (empty){
            out += "EMPTY";
        } else {
            // Add the fluid level
            out += " " + remainingLiquid + " units";
        }
        out += ")";
        return out;
    }
}
