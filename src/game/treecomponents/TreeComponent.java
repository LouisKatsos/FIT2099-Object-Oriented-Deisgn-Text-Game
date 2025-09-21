package game.treecomponents;

import edu.monash.fit2099.engine.actors.Actor;

import game.capabilities.Growable;
import game.effects.Effect;

import java.util.ArrayList;
import java.util.List;

/**
 * TreeComponent is an abstract class for all tree components that can be added to a growable entity.
 *
 * @author Vincent Ngo
 */
public abstract class TreeComponent implements Growable {

    /**
     * The name of this tree component.
     */
    protected final String name;

    /**
     * List of child components for this tree component.
     */
    protected final List<TreeComponent> components = new ArrayList<>();

    /**
     * List of effects that are applied when this component is grown.
     */
    protected final List<Effect> effects = new ArrayList<>();

    /**
     * Constructor for the TreeComponent.
     *
     * @param name the name of the component
     */
    public TreeComponent(String name) {
        this.name = name;
    }

    /**
     * Adds an effect to this component's effect list.
     *
     * @param effect the effect to be added
     */
    public void addEffect(Effect effect) {
        effects.add(effect);
    }

    /**
     * Grows this component on the specified {@link Growable} and returns a description of the growth.
     *
     * @param growable the growable to grow this component on
     * @return a string describing the result of growth
     */
    public String grow(Growable growable) {
        return growString() + growable.addComponent(this);
    }
    /**
     * Applies all effects in this component's effect list to the given growable target.
     *
     * @param actor the actor to apply effects to
     * @return a string describing the result of applying the effects
     */
    public String growEffect(Actor actor) {
        StringBuilder result = new StringBuilder();
        for (Effect effect : effects) {
            effect.apply(actor);
            result.append(effect.effectString(actor));
        }
        return result.toString();
    }

    /**
     * Adds a child TreeComponent to this component.
     *
     * @param component component to add
     * @return a string describing the result of adding the component
     */
    @Override
    public String addComponent(TreeComponent component) {
        components.add(component);
        return growString();
    }

    /**
     * Returns a string indicating the component has grown.
     *
     * @return a message indicating this component has grown
     */
    public String growString() {
        return "it grows a " + name +"...\n";
    }
}
