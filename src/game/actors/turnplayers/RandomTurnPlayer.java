package game.actors.turnplayers;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.NPC;

import java.util.Random;
import java.util.TreeMap;

/**
 * Turn Player which selects a random behaviour and returns the action from the behaviour, does nothing if the behaviour doesn't give a valid action
 *
 * @author Lucas Chan
 */
public class RandomTurnPlayer implements TurnPlayer {
    private Random rand = new Random();

    /**
     * Selects a random behaviour and returns the action from the behaviour, does nothing if the behaviour doesn't give a valid action
     * @param npc the NPC playing the turn
     * @param behaviours the behaviours belonging to the NPC
     * @param map the map containing the NPC
     * @return an Action to be done on the NPC's turn
     */
    @Override
    public Action playTurn(NPC npc, TreeMap<Integer, Behaviour> behaviours, GameMap map) {
        if (behaviours.isEmpty()) return new DoNothingAction();

        Integer[] behaviourKeys = behaviours.keySet().toArray(new Integer[behaviours.size()]);
        Behaviour behaviour = behaviours.get(behaviourKeys[this.rand.nextInt(behaviourKeys.length)]);
        Action action = behaviour.getAction(npc, map);
        if (action == null) return new DoNothingAction();
        return action;
    }
}
