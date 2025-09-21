package game.treecomponents;

import game.effects.HealEffect;
import game.effects.IncreaseAttackEffect;

import java.util.ArrayList;
import java.util.List;

/**
 * Class representing a Leaf tree component.
 *
 * @author Vincent Ngo
 * Modified by:
 * @author Oksana Bednina
 */
public class Leaf extends TreeComponent {

    /**
     * Constructor for Leaf.
     */
    public Leaf() {
        super("Leaf");
        this.addEffect(new IncreaseAttackEffect(1));
        this.addEffect(new HealEffect(5));
    }

    /**
     * Returns the list of growable child components for this Leaf, or in this case,
     * null as leaf does not currently support further growth.
     *
     * @return {@code null} indicating no further grow options
     */
    @Override
    public List<TreeComponent> getGrowOptions() {
        return new ArrayList<>();
    }

}
