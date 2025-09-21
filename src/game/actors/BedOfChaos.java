package game.actors;

import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;

import game.actors.statuseffects.BuffIntrinsicAttackStatusEffect;
import game.actors.turnplayers.TurnPlayer;
import game.capabilities.Growable;
import game.actions.behaviours.GrowableBehaviour;
import game.treecomponents.TreeComponent;
import game.weapons.BaseAttack;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

/**
 * BedOfChaos is a Boss that can grow tree components and
 * increase its attack power as it grows.
 *
 * @author Vincent Ngo
 */
public class BedOfChaos extends Boss implements Growable {
    private final List<Supplier<TreeComponent>> growOptions;
    private Supplier<IntrinsicWeapon> baseAttackFactory;
    private final List<TreeComponent> components;

    /**
     * Constructor for BedOfChaos.
     *
     * @param turnPlayer   the {@link TurnPlayer} that Bed of Chaos uses to choose their behaviour
     * @param growOptions  possible TreeComponents the boss can grow
     */
    public BedOfChaos(TurnPlayer turnPlayer, List<Supplier<TreeComponent>> growOptions) {
        super("Bed Of Chaos", 'T', 1000, turnPlayer, null);
        this.growOptions = growOptions;
        this.components = new ArrayList<>();
        this.addAttribute(GameActorAttributes.ATTACK_POWER, new BaseActorAttribute(25));
        this.baseAttackFactory = () -> new BaseAttack(getAttributeMaximum(GameActorAttributes.ATTACK_POWER), 75);
        this.addStatusEffect(new BuffIntrinsicAttackStatusEffect(baseAttackFactory));
        this.addBehaviour(1, new GrowableBehaviour(this));
    }

    /**
     * Adds a tree component to the BedOfChaos and calls its grow effect.
     *
     * @param component the TreeComponent to be added
     */
    @Override
    public String addComponent(TreeComponent component) {
        components.add(component);
        return component.growEffect(this);
    }

    /**
     * Returns a list of TreeComponents that can be grown for this actor.
     *
     * @return a list of TreeComponents that can be grown
     */
    @Override
    public List<TreeComponent> getGrowOptions() {
        return growOptions.stream().map(Supplier::get).toList();
    }

    /**
     * Grows a new TreeComponent by randomly selecting one from the available options.
     *
     * @param growable target to apply growth to
     */
    @Override
    public String grow(Growable growable) {
        List<TreeComponent> options = getGrowOptions();
        TreeComponent chosen = options.get(new Random().nextInt(options.size()));
        return chosen.grow(growable);

    }

}
