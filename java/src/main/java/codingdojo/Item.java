package codingdojo;

import java.util.Objects;

public class Item {
    public String name;
    public String kind;
    public int power;

    public Item(String name, String kind, int power) {
        this.name = name;
        this.kind = kind;
        this.power = power;
    }

    @Override
    public String toString() {
        return String.format("Item: %s\nKind: %s\nPower: %d\n", name, kind, power);
    }

    public void reduceByUsage() {
        HeroQuest.output.append(String.format("Using the item with kind '%s' and power %d\n", kind, power));

        power /= 2;

        if (power == 0) {
            kind = "Junk";
        }
    }

    public void applyEffectTo(Player player) {
        HeroQuest.output.append(String.format("Applying the effect of %s (%s):\n", name, kind));

        if (Objects.equals(kind, "Health")) {
            player.health += power;
        } else if (Objects.equals(kind, "Strength")) {
            player.strength += power;
        } else if (Objects.equals(kind, "Magic")) {
            player.magic += power;
        } else {
            // ignore unknown item kind
        }
    }

    public void repairBy(Player player) {
        HeroQuest.output.append("Using the repair skill to fix the item:\n");

        int repairAmount = -5 + ((player.craftingSkill * 2) + 1);

        power += repairAmount;

        HeroQuest.output.append(String.format("Repaired the item by %d points. Item's Durability: %d\n", //
                repairAmount, power));
    }
}
