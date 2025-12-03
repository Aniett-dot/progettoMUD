package com.generation.hufflepuff.mud;

import java.util.ArrayList;

public class Entity {
    protected String name, description;
    protected int hp, atk, def;
    protected ArrayList<Item> inventory = new ArrayList<Item>();

    public Entity(String description, String name, int hp) {
        this.description = description;
        this.name = name;
        this.hp = hp;
    }

    //metodo death (skill?)
    //npc drop, interact
}
