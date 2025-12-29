package com.generation.hufflepuff.mud;

public class CombatHandler {
    public static void fight(Player p, Enemy e) throws InterruptedException {
        int playerAttackPower = p.getAtk() + p.getEquippedWeapon().getDamage();
        if (p.getSpd() >= e.getSpd()) {
            while (p.getHp() > 0 && e.getHp() > 0) {
                p.attack(e, playerAttackPower);
                p.equippedWeapon.setDurability(p.equippedWeapon.getDurability()-1);
                Thread.sleep(1000);
                if(e.getHp() <= 0){
                   break;
                }
                e.attack(p, e.getAtk());
                Thread.sleep(1000);
            }
        } else {
            while (p.getHp() > 0 && e.getHp() > 0) {
                e.attack(p, e.getAtk());
                Thread.sleep(1000);
                if (p.getHp() <= 0) {
                    break;
                }
                p.attack(e, playerAttackPower);
                p.equippedWeapon.setDurability(p.equippedWeapon.getDurability()-1);
                Thread.sleep(1000);
            }
        }
        if (e.getHp() <= 0){
            System.out.println("Hai sconfitto "+e.getName());
        } else{
            System.out.println("Sei stato sconfitto!! da "+e.getName());
        }
    }
}
