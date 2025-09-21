package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface used for FollowBehaviour
 *
 * @author Lucas Chan
 */
public interface Follower {
    /**
     * Choose an {@link Actor} to follow.
     * 
     * @param gameMap the map that this follower is on
     * @return an {@link Actor} to follow
     */
    public Actor searchTarget(GameMap gameMap);
}
