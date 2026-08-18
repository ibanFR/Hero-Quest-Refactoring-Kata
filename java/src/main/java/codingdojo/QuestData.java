package codingdojo;

public class QuestData {
    public Player player;
    public Item item;
    public Enemy enemy;

    public QuestData(Player player, Item item, Enemy enemy) {
        this.player = player;
        this.item = item;
        this.enemy = enemy;
    }
}
