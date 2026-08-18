package codingdojo;

import org.approvaltests.Approvals;
import org.junit.jupiter.api.Test;

public class HeroQuestAcceptanceTest {

    @Test
    public void fullScenario() {
        HeroQuest.output.setLength(0);

        QuestData questData = new QuestData(
                new Player("Conan", 100, 7, 15, 12),
                new Item("Healing Potion", "Health", 20),
                new Enemy("Goblin Warlord", 12));
        Player player = questData.player;
        Item item = questData.item;
        Enemy enemy = questData.enemy;

        HeroQuest.output.append("=== QUEST BEGINNING ===\n\n");
        HeroQuest.output.append(player).append("\n");
        HeroQuest.output.append(item).append("\n");

        HeroQuest.output.append("--- Exploring the dungeon... ---\n\n");
        player.fallsDown();
        HeroQuest.output.append(player).append("\n");

        HeroQuest.output.append("--- Using the healing item ---\n\n");
        item.applyEffectTo(player);
        HeroQuest.output.append(player).append("\n");
        HeroQuest.output.append(item).append("\n");

        HeroQuest.output.append("--- Item degradation from repeated use ---\n\n");
        item.reduceByUsage();
        HeroQuest.output.append(item).append("\n");

        item.reduceByUsage();
        HeroQuest.output.append(item).append("\n");

        HeroQuest.output.append("--- Repairing the damaged item ---\n\n");
        item.repairBy(player);
        HeroQuest.output.append(item).append("\n");

        HeroQuest.output.append("=== ENEMY ENCOUNTER ===\n\n");
        HeroQuest.output.append(enemy).append("\n");

        enemy.attack(player);
        HeroQuest.output.append(player).append("\n");

        HeroQuest.output.append("--- Player retaliates ---\n\n");
        player.challenge(enemy, item);
        HeroQuest.output.append(enemy).append("\n");

        Approvals.verify(HeroQuest.output.toString());
    }
}
