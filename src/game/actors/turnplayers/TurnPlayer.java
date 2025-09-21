package game.actors.turnplayers;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.NPC;

import java.util.TreeMap;

/**
 * Interface for TurnPlayers.
 * {@link NPC}s and possibly other actors delegate
 * their {@link Behaviour} and {@link Action} selection
 * to a TurnPlayer.
 *
 * @author Lucas Chan
 */
public interface TurnPlayer {

    /**
     * Select and return an action to perform on the current turn.
     *
     * @param npc the NPC playing the turn
     * @param behaviours the behaviours belonging to the NPC
     * @param map the map containing the NPC
     * @return an Action to be done by the NPC
     */
    abstract Action playTurn(NPC npc, TreeMap<Integer, Behaviour> behaviours, GameMap map);
}
