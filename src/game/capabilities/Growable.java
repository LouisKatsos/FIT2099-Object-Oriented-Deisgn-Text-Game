package game.capabilities;

import game.treecomponents.TreeComponent;

import java.util.List;

/**
 * Interface representing an entity that can grow tree components.
 *
 * @author Vincent Ngo
 */
public interface Growable {

    /**
     * Adds a TreeComponent to this Growable entity.
     *
     * @param component the TreeComponent to add
     * @return a message about the component being added
     */
    String addComponent(TreeComponent component);

    /**
     * Returns a list of TreeComponent options that can be grown.
     *
     * @return a list of TreeComponent options that can be grown
     */
    List<TreeComponent> getGrowOptions();

    /**
     * Grows a new TreeComponent on the target Growable entity.
     *
     * @param growable the target entity to grow on
     * @return a message about the component growing
     */
    String grow(Growable growable);

}
