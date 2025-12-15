package com.generation.hufflepuff.mud;

public class CombatHandler {

    public static void fight(Player p, Enemy e) throws InterruptedException {
        int playerAttackPower = p.getAtk() + p.getEquippedWeapon().getDamage();

        if(p.getSpd() >= e.getSpd()){
            while (p.getHp() > 0 && e.getHp() > 0){
                p.attack(e, playerAttackPower);
                Thread.sleep(1000);
                e.attack(p,e.getAtk());
                Thread.sleep(1000);
            }


        }else{

            while (p.getHp() > 0 && e.getHp() > 0){
                e.attack(p, e.getAtk());
                Thread.sleep(1000);
                p.attack(e, playerAttackPower);
                Thread.sleep(1000);
            }

        }

    }



}
