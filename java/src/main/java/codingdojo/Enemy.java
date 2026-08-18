package codingdojo;

public class Enemy {
    public String name;
    public int power;

    public Enemy(String name, int power) {
        this.name = name;
        this.power = power;
    }

    @Override
    public String toString() {
        return String.format("Enemy: %s\nPower: %d\n", name, power);
    }

    public void attack(Player player) {
        HeroQuest.output.append(String.format("The enemy '%s' attacks!\n", name));
        int damage = power;

        if (player.strength > power) {
            damage = damage / 2;
            HeroQuest.output.append("Player's strength allows them to reduce the damage!\n");
        }

        player.takeDamage(damage);
    }

    public void defendAgainst(int attackPower) {
        if (attackPower > power) {
            power = power - (attackPower / 2);
            HeroQuest.output.append(String.format("The player defeats the enemy! Enemy power reduced to %d\n", power));
        } else {
            HeroQuest.output.append("The enemy is too strong. The player retreats!\n");
        }
    }
}
