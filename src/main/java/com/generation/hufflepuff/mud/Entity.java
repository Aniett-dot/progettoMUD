package com.generation.hufflepuff.mud;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;

public class Entity {
    protected String name, description;
    protected int hp, atk, def;
    protected Inventory inventory;
    protected Room current;

    public Entity(String description, String name, int hp, Room current) {
        this.description = description;
        this.name = name;
        this.hp = hp;
        this.inventory = new StandardInventory();
        this.current = current;
    }

    public boolean pickObject(String name){
        Optional<Item> oi = current.removeItem(name);
        if (oi.isEmpty()){
            return false;
        }
        boolean added = inventory.addItem(oi.get());
        return added;
    }
    //metodo death (skill?)
    //npc drop, interact
}
