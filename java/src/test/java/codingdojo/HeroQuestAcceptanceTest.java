package codingdojo;

import org.approvaltests.Approvals;
import org.junit.jupiter.api.Test;

public class HeroQuestAcceptanceTest {

    @Test
    public void fullScenario() {
        HeroQuest.output.setLength(0);

        QuestData questData = new QuestData();
        questData.player.name = "Conan";
        questData.player.health = 100;
        questData.player.strength = 7;
        questData.player.magic = 15;
        questData.player.craftingSkill = 12;
        questData.item.name = "Healing Potion";
        questData.item.kind = "Health";
        questData.item.power = 20;
        questData.enemy.name = "Goblin Warlord";
        questData.enemy.power = 12;

        HeroQuest.output.append("=== QUEST BEGINNING ===\n\n");
        String result = HeroQuest.playerToString(questData.player);
        HeroQuest.output.append(result).append("\n");

        result = HeroQuest.itemToString(questData.item);
        HeroQuest.output.append(result).append("\n");

        HeroQuest.output.append("--- Exploring the dungeon... ---\n\n");
        HeroQuest.playerFallsDown(questData.player);
        result = HeroQuest.playerToString(questData.player);
        HeroQuest.output.append(result).append("\n");

        HeroQuest.output.append("--- Using the healing item ---\n\n");
        HeroQuest.itemApplyEffectToPlayer(questData.item, questData.player);

        result = HeroQuest.playerToString(questData.player);
        HeroQuest.output.append(result).append("\n");

        result = HeroQuest.itemToString(questData.item);
        HeroQuest.output.append(result).append("\n");

        HeroQuest.output.append("--- Item degradation from repeated use ---\n\n");
        HeroQuest.itemReduceByUsage(questData.item);
        result = HeroQuest.itemToString(questData.item);
        HeroQuest.output.append(result).append("\n");

        HeroQuest.itemReduceByUsage(questData.item);
        result = HeroQuest.itemToString(questData.item);
        HeroQuest.output.append(result).append("\n");

        HeroQuest.output.append("--- Repairing the damaged item ---\n\n");
        HeroQuest.itemRepair(questData.player, questData.item);
        result = HeroQuest.itemToString(questData.item);
        HeroQuest.output.append(result).append("\n");

        HeroQuest.output.append("=== ENEMY ENCOUNTER ===\n\n");
        result = HeroQuest.enemyToString(questData.enemy);
        HeroQuest.output.append(result).append("\n");

        HeroQuest.enemyAttackPlayer(questData.enemy, questData.player);
        result = HeroQuest.playerToString(questData.player);
        HeroQuest.output.append(result).append("\n");

        HeroQuest.output.append("--- Player retaliates ---\n\n");
        HeroQuest.playerChallengeEnemy(questData.player, questData.item, questData.enemy);
        result = HeroQuest.enemyToString(questData.enemy);
        HeroQuest.output.append(result).append("\n");

        Approvals.verify(HeroQuest.output.toString());
    }
}
