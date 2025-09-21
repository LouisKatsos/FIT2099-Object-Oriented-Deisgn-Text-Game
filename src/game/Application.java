package game;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;

import game.actors.Player;
import game.actors.Sellen;
import game.actors.SpiritGoat;
import game.actors.turnplayers.PriorityTurnPlayer;
import game.displays.FancyMessage;
import game.effects.HealEffect;
import game.grounds.*;
import game.grounds.crops.AppleTree;
import game.grounds.crops.BloodOrangeTree;
import game.grounds.crops.Bloodrose;
import game.grounds.crops.Inheritree;
import game.grounds.crops.MysticTree;
import game.grounds.liquids.Blood;
import game.grounds.liquids.Water;
import game.items.Fruit;
import game.items.Seed;
import game.items.Talisman;
import game.items.WateringCan;
import game.actors.BedOfChaos;
import game.actors.Beorn;
import game.actors.Cow;
import game.actors.GoldenBeetle;
import game.actors.Guts;
import game.actors.MerchantKale;
import game.actors.Mouse;
import game.actors.OmenSheep;
import game.treecomponents.TreeComponent;
import game.treecomponents.Branch;
import game.treecomponents.Leaf;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

import static java.util.Map.entry;

/**
 * The main class to setup and run the game.
 *
 * @author Adrian Kristanto
 * Modified by:
 * @author Lucas Chan
 * @author Louis Katsos
 * @author Anthony Wilson
 * @author Oksana Bednina
 */
public class Application {

    /**
     * Application entrypoint.
     * 
     * @param args Application arguments
     */
    public static void main(String[] args) {

        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(
                new Blight(),           // x
                new Wall(),             // #
                new Floor(),            // _
                new Soil(),             // .
                new Water(),            // ~
                new Blood(),            // %
                new AppleTree(),        // P
                new BloodOrangeTree(),  // q
                new MysticTree()        // &
        );

        // Define the map for the Valley of the Inheritree
        List<String> valleyMap = Arrays.asList(
                "xxxx...xxxxxxxxxxxxxxxxxxxxxxx........xx",
                "xxx.....xxxxxxx..xxxxxxxxxxxxx.........x",
                "..........xxxx....xxxxxxxxxxxxxx.......x",
                "....xxx...........xxxxxxxxxxxxxxx.....xx",
                "...xxxxx...........xxxxxxxxxxxxxx.....xx",
                "...xxxxxxxxxx.......xxxxxxxx...xx......x",
                "....xxxxxxxxxx........xxxxxx...xxx......",
                "....xxxxxxxxxxx.........xxx....xxxx.....",
                "....xxxxxxxxxxx................xxxx.....",
                "...xxxx...xxxxxx.....#####.....xxx......",
                "...xxx....xxxxx..&...#___#......x.......",
                "..xxxx...xxxxxx.qP...#___#..~~&.........",
                "xxxxx...xxxxxxx%.....##_##..~~q........x",
                "xxxxx..xxxxxxxx%%%...........P........xx",
                "xxxxx..xxxxxxxxx%%%...................xx");

        GameMap valley = new GameMap("Valley of the Inheritree", groundFactory, valleyMap);
        world.addGameMap(valley);

        // Define the map for Limveld
        List<String> limveldMap = Arrays.asList(
                ".............xxxx",
                "..............xxx",
                "................x",
                ".................",
                "................x",
                "...............xx",
                "..............xxx",
                "..............xxx",
                "..............xxx",
                ".............xxxx",
                ".............xxxx",
                "....xxx.....xxxxx",
                "....xxxx...xxxxxx");

        GameMap limveld = new GameMap("Limveld", groundFactory, limveldMap);
        world.addGameMap(limveld);

        // Add teleportation circles between the Valley and Limveld
        valley.at(22, 13).setGround(new TeleportationCircle("Valley of the Inheritree",
                new HashMap<>(Map.ofEntries(entry("Limveld", limveld.at(9, 12))))
        ));

        limveld.at(9, 12).setGround(new TeleportationCircle("Valley of the Inheritree",
                new HashMap<>(Map.ofEntries(entry("Valley of the Inheritree", valley.at(36, 1))))
        ));

        // BEHOLD, ELDEN THING!
        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        // Add the player to the world (starting in the Valley)
        Player player = new Player("Farmer", '@', 100, 200);
        world.addPlayer(player, valley.at(23, 13));
        //world.addPlayer(player, limveld.at(11, 6));
        
        // Add starting items to the player's inventory
        player.addItemToInventory(new Seed(new Inheritree()));
        player.addItemToInventory(new Seed(new Bloodrose()));
        player.addItemToInventory(new WateringCan());
        player.addItemToInventory(new Fruit("Apple", Arrays.asList(new HealEffect(10))));

        // Add initial items to the world
        valley.at(24, 11).addItem(new Talisman());
        
        // Add initial NPCs to the world
        valley.at(21, 14).addActor(new SpiritGoat(new PriorityTurnPlayer()));
        valley.at(24, 14).addActor(new OmenSheep(new PriorityTurnPlayer()));
        valley.at(23, 14).addActor(new GoldenBeetle(new PriorityTurnPlayer()));
        valley.at(22, 11).addActor(new Sellen(new PriorityTurnPlayer()));
        valley.at(23, 11).addActor(new MerchantKale(new PriorityTurnPlayer()));
        valley.at(20, 12).addActor(new Guts(new PriorityTurnPlayer()));
        valley.at(26, 12).addActor(new Beorn(new PriorityTurnPlayer()));
        valley.at(22, 14).addActor(new Cow(new PriorityTurnPlayer()));
        valley.at(33, 14).addActor(new Mouse(new PriorityTurnPlayer()));

        // Add the Bed of Chaos to the middle of Limveld
        int middleRow = limveldMap.size() / 2;
        int middleCol = limveldMap.get(0).length() / 2;
        List<Supplier<TreeComponent>> bedOfChaosGrowOptions = List.of(
                Branch::new,
                Leaf::new
        );
        limveld.at(middleCol, middleRow).addActor(new BedOfChaos(new PriorityTurnPlayer(), bedOfChaosGrowOptions));
        
        // Start the game
        world.run();

        // YOU DIED
        for (String line : FancyMessage.YOU_DIED.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }
}
