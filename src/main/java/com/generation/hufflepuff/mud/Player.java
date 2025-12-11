package com.generation.hufflepuff.mud;

import java.awt.*;

public class Player extends Entity {
    protected int cons, str, dex, spd;
    protected int money;
    protected Weapon equippedWeapon;
    protected WorldMap worldMap;

    public Player(String description, String name, int hp, Room currentRoom, WorldMap worldMap) {
        super(description, name, hp, currentRoom);
        this.worldMap = worldMap;
        inventory = new StandardInventory();
        StandardInventory standardInventory = (StandardInventory)inventory;
        standardInventory.setMaxWeight(999);
    }

    //metodo changeRoom
    public void changeRoom(String direction) {
        switch (direction) {
            case "NORTH":
                tryMovingToCoordinates(0, 1);
                break;
            case "SOUTH":
                tryMovingToCoordinates(0,-1);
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

    public void tryMovingToCoordinates(int x, int y) {
        Point northCoordinates = findNewCoordinates(x, y);
        if (worldMap.roomsMap.containsKey(northCoordinates)) {
            currentRoom = worldMap.roomsMap.get(northCoordinates);
            currentRoom.enterRoom();
            InputHandler.selectPlayerAction(InputHandler.readInput());
        } else {
            IO.println("Non puoi andare da quella parte!");
            InputHandler.selectPlayerAction(InputHandler.readInput());
        }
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

}
