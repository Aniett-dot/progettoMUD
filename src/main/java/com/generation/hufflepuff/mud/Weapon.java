package com.generation.hufflepuff.mud;

public class Weapon extends Item implements Equipable {
    private int durability;
    private int damage;

    public Weapon(String name, String description, int moneyValue, int weight, int durability, int damage) {
        super(name, description, moneyValue, weight);
        this.durability = durability;
        this.damage = damage;
    }

    public int getDurability() {
        return durability;
    }

    public void setDurability(int durability) {
        this.durability = durability;
    }

    public int getDamage() {
        return damage;
    }

    @Override
    public void equip(Player p) {
        p.setEquippedWeapon(this);
    }
}
