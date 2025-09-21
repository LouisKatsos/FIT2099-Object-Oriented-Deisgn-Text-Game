package game.treecomponents;

import game.capabilities.Growable;
import game.effects.IncreaseAttackEffect;

import java.util.List;

/**
 * Class representing a Branch tree component.
 *
 * @author Vincent Ngo
 */
public class Branch extends TreeComponent {

    /**
     * Constructor for Branch.
     */
    public Branch() {
        super("Branch");
        this.addEffect(new IncreaseAttackEffect(3));
    }

    /**
     * Returns the list of growable child components for this Branch.
     *
     * @return a list of growable child components for this Branch
     */
    @Override
    public List<TreeComponent> getGrowOptions() {
        return List.of(new Branch(), new Leaf());
    }

    /**
     * Grows this Branch on the growable passed, then randomly selects and grows
     * an additional component from the list of grow options.
     *
     * @param growable the growable to which this component is added
     */
    @Override
    public String grow(Growable growable) {
        StringBuilder result = new StringBuilder();
        result.append(super.grow(growable));
        super.grow(growable);
        List<TreeComponent> options = getGrowOptions();
        TreeComponent newComponent = options.get((int) (Math.random() * options.size()));
        result.append(name).append(" is growing...\n");
        result.append(newComponent.grow(growable));
        return result.toString();

    }




}
