package codingdojo;

import java.util.Objects;

public class HeroQuest {

    public static StringBuilder output = new StringBuilder();

    public static String playerToString(Player player) {
        return String.format("%s's Attributes:\nHealth: %d\nStrength: %d\nMagic: %d\nCrafting Skill: %d\n", //
                player.name, player.health, player.strength, player.magic, player.craftingSkill);
    }

    public static String enemyToString(Enemy enemy) {
        return String.format("Enemy: %s\nPower: %d\n", enemy.name, enemy.power);
    }

    public static String itemToString(Item item) {
        return String.format("Item: %s\nKind: %s\nPower: %d\n", item.name, item.kind, item.power);
    }

    public static void playerFallsDown(Player player) {
        output.append("Player drops off a cliff.\n");

        if (player.strength < 5) {
            player.health -= 10;
            output.append("Player's strength is too small. Health decreases by 10.\n");
        }
    }

    public static void itemReduceByUsage(Item item) {
        output.append(String.format("Using the item with kind '%s' and power %d\n", item.kind, item.power));

        item.power /= 2;

        if (item.power == 0) {
            item.kind = "Junk";
        }
    }

    public static void itemApplyEffectToPlayer(Item item, Player player) {
        output.append(String.format("Applying the effect of %s (%s):\n", item.name, item.kind));

        if (Objects.equals(item.kind, "Health")) {
            player.health += item.power;
        } else if (Objects.equals(item.kind, "Strength")) {
            player.strength += item.power;
        } else if (Objects.equals(item.kind, "Magic")) {
            player.magic += item.power;
        } else {
            // ignore unknown item kind
        }
    }

    public static void itemRepair(Player player, Item item) {
        output.append("Using the repair skill to fix the item:\n");

        int repairAmount = -5 + ((player.craftingSkill * 2) + 1);

        item.power += repairAmount;

        output.append(String.format("Repaired the item by %d points. Item's Durability: %d\n", //
                repairAmount, item.power));
    }

    public static void enemyAttackPlayer(Enemy enemy, Player player) {
        output.append(String.format("The enemy '%s' attacks!\n", enemy.name));
        int damage = enemy.power;

        if (player.strength > enemy.power) {
            damage = damage / 2;
            output.append("Player's strength allows them to reduce the damage!\n");
        }

        player.health = player.health - damage;
        output.append(String.format("Player takes %d damage. Health is now: %d\n", damage, player.health));
    }

    public static void playerChallengeEnemy(Player player, Item item, Enemy enemy) {
        output.append(String.format("The player challenges %s!\n", enemy.name));
        int playerAttackPower = player.strength + (item.power > 0 ? item.power / 2 : 0);

        if (playerAttackPower > enemy.power) {
            enemy.power = enemy.power - (playerAttackPower / 2);
            output.append(String.format("The player defeats the enemy! Enemy power reduced to %d\n", enemy.power));
        } else {
            output.append("The enemy is too strong. The player retreats!\n");
        }
    }
}
