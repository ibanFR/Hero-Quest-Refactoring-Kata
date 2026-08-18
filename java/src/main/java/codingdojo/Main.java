package codingdojo;

public class Main {
    public static void main(String[] args) {
        HeroQuest.output = new StringBuilder();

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

        System.out.println(HeroQuest.playerToString(questData.player));
    }
}
