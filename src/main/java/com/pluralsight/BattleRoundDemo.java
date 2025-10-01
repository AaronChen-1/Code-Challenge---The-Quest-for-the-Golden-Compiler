package com.pluralsight;

public class BattleRoundDemo {
    public static int battleRound(int currentHp, int enemyDamage){
        System.out.println("Enemy hits for " + enemyDamage + "!");
        int newHp = currentHp - enemyDamage;
        if (newHp < 0) newHp = 0;
        return newHp;
    }

    public static void main(String[] args) {
        int hp = 40;
        battleRound(hp, 15);
        System.out.println("After round hp: " + hp);
    }
}
