package com.generation.hufflepuff.mud;

import java.util.ArrayList;
import java.util.HashMap;

public class Room {
    protected int id;
    protected String name, description;
    protected ArrayList<Entity> roomEntities = new ArrayList<Entity>();
    protected ArrayList<Item> roomItems = new ArrayList<Item>();
    protected HashMap<String, Room> adjacentRooms = new HashMap<String, Room>();

    public Room(int id, String name, String description, HashMap<String, Room> exits) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.adjacentRooms = exits;
    }

    public Room() {}

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public HashMap<String, Room> getExits() {
        return adjacentRooms;
    }

    public void setExits(HashMap<String, Room> exits) {
        this.adjacentRooms = exits;
    }
}
