package game.actors.turnplayers;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.NPC;

import java.util.TreeMap;

/**
 * Turn Player which goes through each behaviour based on their priority and selects the first valid action
 *
 * @author Lucas Chan
 */
public class PriorityTurnPlayer implements TurnPlayer {

    /**
     * Goes through each behaviour based on their priority and selects the first valid action
     *
     * @param npc the NPC playing the turn
     * @param behaviours the behaviours belonging to the NPC
     * @param map the map containing the NPC
     * @return an Action to be done on the NPC's turn
     */
    @Override
    public Action playTurn(NPC npc, TreeMap<Integer, Behaviour> behaviours, GameMap map) {
        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.getAction(npc, map);
            if (action != null) {
                return action;
            }
        }

        return new DoNothingAction();
    }
}
