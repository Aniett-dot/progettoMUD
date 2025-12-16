package com.generation.hufflepuff.mud;

import java.util.Random;

public class Enemy extends Entity {
    private int spd;
    private final Random DICE = new Random();

    public Enemy(String description, String name, int hp, Room currentRoom, int atk, int def, int spd) {
        super(description, name, hp, currentRoom);
        this.atk = atk;
        this.def = def;
        this.spd = spd;
    }

    public Enemy(String description, String name, int hp, int atk, int def, int spd) {
        super(description, name, hp);
        this.atk = atk;
        this.def = def;
        this.spd = spd;
    }

    public int getSpd() {
        return spd;
    }

    @Override
    public void flee() {

    }
}
