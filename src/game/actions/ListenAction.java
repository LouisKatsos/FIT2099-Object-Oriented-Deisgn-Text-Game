package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.ArrayList;
import java.util.Random;

/**
 * Class representing an action to listen to a monologue.
 * 
 * @author Lucas Chan
 */
public class ListenAction extends Action {
    /**
     * Store the Listenable being listened to
     */
    private Listenable listenable;
    
    /**
     * Store the list of available monologues
     */
    private ArrayList<String> monologues;
    
    /**
     * Store the direction of the Listenable for display purposes
     */
    private String direction;

    private final Random rand = new Random();

    /**
     * Constructor.
     *
     * @param listenable  the Listenable being listened to
     * @param monologues  the monologue pool
     * @param direction   the direction of the Listenable from the Actor performing the Action (only used for display purposes)
     */
    public ListenAction(Listenable listenable, ArrayList<String> monologues, String direction) {
        this.listenable = listenable;
        this.monologues = monologues;
        this.direction = direction;
    }

    /**
     * Perform the ListenAction, generating the string representation
     * of a randomly chosen monologue from the Listenable.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return String.format(
                "%s: %s",
                this.listenable,
                this.monologues.get(this.rand.nextInt(this.monologues.size()))
        );
    }

    @Override
    public String menuDescription(Actor actor) {
        return String.format("%s listens to %s at %s", actor, this.listenable, this.direction);
    }
}
