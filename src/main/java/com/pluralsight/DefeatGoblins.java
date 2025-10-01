package com.pluralsight;

public class DefeatGoblins {
    public static void main(String[] args) {
        int health = 100;
        int gold = 0;

        for(int goblin = 1; goblin <= 5; goblin++){
            System.out.println("Defeated goblin #" + goblin + "!");
            health -=8;
            gold +=10;
        }

        System.out.println("Final HP: " + health + "Final Gold: " + gold);
    }
}
