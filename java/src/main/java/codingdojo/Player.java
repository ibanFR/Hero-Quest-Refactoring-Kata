package codingdojo;

public class Player {
    public String name;
    public int health;
    public int strength;
    public int magic;
    public int craftingSkill;

    public Player(String name, int health, int strength, int magic, int craftingSkill) {
        this.name = name;
        this.health = health;
        this.strength = strength;
        this.magic = magic;
        this.craftingSkill = craftingSkill;
    }

    @Override
    public String toString() {
        return String.format("%s's Attributes:\nHealth: %d\nStrength: %d\nMagic: %d\nCrafting Skill: %d\n", //
                name, health, strength, magic, craftingSkill);
    }

    public void fallsDown() {
        HeroQuest.output.append("Player drops off a cliff.\n");

        if (strength < 5) {
            health -= 10;
            HeroQuest.output.append("Player's strength is too small. Health decreases by 10.\n");
        }
    }

    public void takeDamage(int damage) {
        health = health - damage;
        HeroQuest.output.append(String.format("Player takes %d damage. Health is now: %d\n", damage, health));
    }

    public void challenge(Enemy enemy, Item item) {
        HeroQuest.output.append(String.format("The player challenges %s!\n", enemy.name));
        int attackPower = strength + (item.power > 0 ? item.power / 2 : 0);

        enemy.defendAgainst(attackPower);
    }
}
