package com.generation.hufflepuff.mud;

import java.awt.*;

public class Player extends Entity {
    protected int cons, str, dex, spd;
    protected int money;
    protected Weapon equippedWeapon;
    protected WorldMap worldMap;
    protected StandardInventory standardInventory;
    protected String role;

    public Player(String name, String description, String role, int hp, Room currentRoom, WorldMap worldMap, Weapon equippedWeapon) {
        super(name, description, hp, currentRoom);
        this.role = role;
        this.worldMap = worldMap;
        inventory = new StandardInventory();
        standardInventory = (StandardInventory) inventory;
        standardInventory.setMaxWeight(999);
        this.equippedWeapon= equippedWeapon;
    }

    public void changeRoom(String direction) throws InterruptedException {
        switch (direction) {
            case "NORTH":
                tryMovingToCoordinates(0, 1);
                break;
            case "SOUTH":
                tryMovingToCoordinates(0, -1);
                break;
            case "EAST":
                tryMovingToCoordinates(1, 0);
                break;
            case "WEST":
                tryMovingToCoordinates(-1, 0);
                break;
            default:
                IO.println("Inserire una direzione valida.");
                InputHandler.selectPlayerAction(InputHandler.readInput());
                break;
        }
    }

    public Point findNewCoordinates(int x, int y) {
        return new Point(currentRoom.getCoordinates().x + x, currentRoom.getCoordinates().y + y);
    }

    public void tryMovingToCoordinates(int x, int y) throws InterruptedException {
        Point coordinates = findNewCoordinates(x, y);
        if (worldMap.roomsMap.containsKey(coordinates)) {
            currentRoom = worldMap.roomsMap.get(coordinates);
            currentRoom.enterRoom(this);
            InputHandler.selectPlayerAction(InputHandler.readInput());
        } else {
            IO.println("Non puoi andare da quella parte!");
            InputHandler.selectPlayerAction(InputHandler.readInput());
        }
    }

    @Override
    public String toString() {
        return  "name = " + name +
                ", description = " + description +
                ", class = " + role +
                ", cons = " + cons +
                ", str = " + str +
                ", dex = " + dex +
                ", spd = " + spd +
                ", money = " + money +
                ", equippedWeapon = " + equippedWeapon +
                ", weaponDurability = " + equippedWeapon.getDurability() +
                ", hp = " + hp +
                ", atk = " + (atk+equippedWeapon.getDamage()) +
                ", def = " + def;
    }

    public Room getCurrentRoom() {
        return this.currentRoom;
    }

    public void setCurrentRoom(Room currentRoom) {
        this.currentRoom = currentRoom;
    }

    public void setCons(int cons) {
        this.cons = cons;
    }

    public void setStr(int str) {
        this.str = str;
    }

    public void setDex(int dex) {
        this.dex = dex;
    }

    public void setSpd(int spd) {
        this.spd = spd;
    }

    public Weapon getEquippedWeapon() {
        return equippedWeapon;
    }

    public void setEquippedWeapon(Weapon equippedWeapon) {
        this.equippedWeapon = equippedWeapon;
    }

    public StandardInventory getStandardInventory() {
        return standardInventory;
    }

    public Item getItemFromInventory(String name){
        return standardInventory.getItemFromName(name);
    }

    public int getSpd() {
        return spd;
    }

    @Override
    public void flee() {

    }
}
