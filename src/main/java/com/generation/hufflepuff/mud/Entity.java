package com.generation.hufflepuff.mud;

import java.util.ArrayList;

public class Entity {
    protected String name, description;
    protected int hp, atk, def; //stats basiche, anche dei nemici
    protected ArrayList<Item> inventory = new ArrayList<Item>();

    public Entity(String description, String name, int hp) {
        this.description = description;
        this.name = name;
        this.hp = hp;
        //atk e def non servono agli npc quindi non li metto nel costruttore
        //inventory non è da passare anche alle altre entità perché sennò dovrei inizializzarla
        //e passare i valori all'interno
    }

    //metodo death (skill?)
    //npc drop, interact
}
