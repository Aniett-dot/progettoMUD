package com.generation.hufflepuff.mud;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public class Room {
    protected int id;
    protected String name, description;
    protected ArrayList<Entity> roomEntities = new ArrayList<Entity>();
    protected StandardInventory inventory = new StandardInventory();
    protected Point coordinates;
    protected boolean shouldFight;

    public void enterRoom(Player p) throws InterruptedException {
        System.out.println(this.description);
        if(!roomEntities.isEmpty()){
            for(Entity e : roomEntities){
                System.out.println(e);
            }
        }
        if (!inventory.getITEMS_MAP().isEmpty()) {
            System.out.println("Nella stanza trovi: ");
            IO.println(inventory.toString());
        }
        if (shouldFight) {
            var roomEnemies=roomEntities.stream()
                            .filter(entity -> entity instanceof Enemy).toList();
            for(Entity e: roomEnemies){
                CombatHandler.fight(p, (Enemy) e);
                roomEntities.remove(e);
            }

        }
    }

    public Room(int id, String name, String description, Point coordinates) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.coordinates = coordinates;
        inventory.setMaxWeight(999);
    }

    public Room(int id, String name, String description, Point coordinates, List<Item> items) {
        this(id, name, description, coordinates);
        for (Item i : items) {
            inventory.addItem(i);
        }
    }

    public Room(int id, String name, String description, Point coordinates, List<Item> items, List<Entity> entities, boolean shouldFight) {
        this(id, name, description, coordinates);
        for (Item i : items) {
            inventory.addItem(i);
        }
        roomEntities.addAll(entities);
        this.shouldFight = shouldFight;
    }

    public Room(int id, String name, String description, Point coordinates, List<Entity> entities, boolean shouldFight) {
        this(id, name, description, coordinates);
        roomEntities.addAll(entities);
        this.shouldFight = shouldFight;
    }

    public Optional<Item> removeItem(String name) {
        return this.inventory.removeItem(name);
    }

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

    public Point getCoordinates() {
        return coordinates;
    }

    public ArrayList<Entity> getRoomEntities() {
        return roomEntities;
    }

    public void setRoomEntities(ArrayList<Entity> roomEntities) {
        this.roomEntities = roomEntities;
    }
}
