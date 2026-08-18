package codingdojo;

public class Main {
    public static void main(String[] args) {
        HeroQuest.output = new StringBuilder();

        QuestData questData = new QuestData(
                new Player("Conan", 100, 7, 15, 12),
                new Item("Healing Potion", "Health", 20),
                new Enemy("Goblin Warlord", 12));

        System.out.println(HeroQuest.playerToString(questData.player));
    }
}
