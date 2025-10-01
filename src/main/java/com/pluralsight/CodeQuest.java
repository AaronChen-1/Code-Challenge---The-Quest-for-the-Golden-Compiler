package com.pluralsight;

public class CodeQuest {
    // method: take damage
    public static int takeDamage(int hp, int damage) {
        System.out.println("Ouch! Took " + damage + " damage.");
        hp -= damage;
        if (hp < 0) hp = 0;
        return hp;
    }

    // method: loot coins
    public static int loot(int gold, int amount) {
        gold += amount;
        System.out.println("Looted " + amount + " gold. Total: " + gold);
        return gold;
    }

    public static void main(String[] args) {
        String hero = "You";
        int hp = 100;
        int gold = 0;

        System.out.println(hero + " enters the Cave of Loops with HP=" + hp);

        // fight 4 Looplings
        for (int i = 1; i <= 4; i++) {
            System.out.println("Loopling #" + i + " appears!");
            hp = takeDamage(hp, 12); // each hits for 12
            gold = loot(gold, 7);    // you loot 7 gold each
        }

        System.out.println("After the dungeon: HP=" + hp + ", Gold=" + gold);
    }
}
