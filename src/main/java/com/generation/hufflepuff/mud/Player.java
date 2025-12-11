package com.generation.hufflepuff.mud;

public class Player extends Entity {
    protected int cons, str, dex, spd;
    protected int money;
    protected Weapon equippedWeapon;

    public Player(String description, String name, int hp, Room currentRoom) {
        super(description, name, hp, currentRoom);
    }

    //metodo changeRoom
    public void changeRoom(String direction) {
        if (currentRoom.adjacentRooms.containsKey(direction)) { // controlla se la stringa è presente in adjacementRooms
            currentRoom = currentRoom.adjacentRooms.get(direction);
            currentRoom.enterRoom();
            InputHandler.selectPlayerAction(InputHandler.readInput());
        } else {
            System.out.println("Non puoi andare da quella parte");
            InputHandler.selectPlayerAction(InputHandler.readInput());
        }

    }

    public Room getCurrentRoom() {
        return this.currentRoom;
    }

    public void setCurrentRoom(Room currentRoom) {
        this.currentRoom = currentRoom;
    }
}
