package com.generation.hufflepuff.mud;

import java.util.Optional;
import java.util.Random;

public abstract class Entity implements Fightable{
    protected String name, description;
    protected int hp, atk, def;
    protected Inventory inventory;
    protected Room currentRoom;
    protected Random dice = new Random();

    public Entity(String name, String description, int hp, Room currentRoom) {
        this.description = description;
        this.name = name;
        this.hp = hp;
        this.inventory = new StandardInventory();
        this.currentRoom = currentRoom;
    }

    public Entity(String name, String description, int hp) {
        this.description = description;
        this.name = name;
        this.hp = hp;
        this.inventory = new StandardInventory();
    }

    public boolean pickObject(String name) {
        Optional<Item> oi = currentRoom.removeItem(name);
        if (oi.isEmpty()) {
            return false;
        }
        return inventory.addItem(oi.get());
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public int getAtk() {
        return atk;
    }

    public int getDef() {
        return def;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void setAtk(int atk) {
        this.atk = atk;
    }

    public void setDef(int def) {
        this.def = def;
    }

    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void attack(Entity e, int attackPower) {
        int roll = dice.nextInt(1,21);
        int dmg;

        if(roll == 1){

            System.out.println("\u001B[31m"+name+ "\u001B[0m" + " ha missato male");

        }else if (roll < e.getDef()){

            dmg = attackPower/2;
            e.setHp(e.getHp() - dmg);
            System.out.println("\u001B[31m"+name+ "\u001B[0m" + " ha colpito infliggendo " + dmg);

        } else if (roll > e.getDef() && roll != 20) {
            dmg = attackPower;
            e.setHp(e.getHp() - dmg);
            System.out.println("\u001B[31m"+name+ "\u001B[0m" + " ha colpito infliggendo " + dmg);
        }else{

            dmg = attackPower*2;
            e.setHp(e.getHp() - dmg);
            System.out.println("\u001B[31m"+name+ "\u001B[0m" + " ha colpito infliggendo un colpo critico di " + dmg);

        }
    }

    @Override
    public void flee() {

    }

    @Override
    public String toString() {
        return "Ti trovi nella stanza con: " +name+ "\n"+
                "Descrizione: " +description;
    }
}
