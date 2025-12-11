package com.generation.hufflepuff.mud;

import java.util.Optional;

public class Entity {
    protected String name, description;
    protected int hp, atk, def;
    protected Inventory inventory;
    protected Room currentRoom;

    public Entity(String description, String name, int hp, Room currentRoom) {
        this.description = description;
        this.name = name;
        this.hp = hp;
        this.inventory = new StandardInventory();
        this.currentRoom = currentRoom;
    }

    public boolean pickObject(String name) {
        Optional<Item> oi = currentRoom.removeItem(name);
        if (oi.isEmpty()) {
            return false;
        }
        boolean added = inventory.addItem(oi.get());
        return added;
    }
    //metodo death (skill?)
    //npc drop, interact
}
