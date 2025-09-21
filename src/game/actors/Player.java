package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Menu;

import game.capabilities.Ability;
import game.weapons.BareFist;

/**
 * Class representing the Player.
 *
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 * @author Lucas Chan
 */
public class Player extends Actor {
    /**
     * Constructor.
     *
     * @param name        Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints   Player's starting number of hitpoints
     * @param stamina     Player's starting amount of stamina
     */
    public Player(String name, char displayChar, int hitPoints, int stamina) {
        super(name, displayChar, hitPoints);
        this.addAttribute(BaseActorAttributes.STAMINA, new BaseActorAttribute(stamina));
        this.addCapability(Status.HOSTILE_TO_ENEMY);
        this.addCapability(Ability.EAT);
        this.addCapability(Ability.GIFT);
        this.addCapability(Status.FOLLOWABLE);
        this.addCapability(Status.CAN_LISTEN);
        this.addCapability(Status.CAN_BUY);
        this.addCapability(Status.CAN_TELEPORT);

        this.setIntrinsicWeapon(new BareFist());
    }

    @Override
    public String toString() {
        return String.format("%s, HP: (%d/%d), Stamina: (%d/%d), Runes: %d",
                this.name,
                this.getAttribute(BaseActorAttributes.HEALTH),
                this.getAttributeMaximum(BaseActorAttributes.HEALTH),
                this.getAttribute(BaseActorAttributes.STAMINA),
                this.getAttributeMaximum(BaseActorAttributes.STAMINA),
                this.getBalance()
        );
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        // return/print the console menu
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }
}
