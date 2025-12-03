package com.generation.hufflepuff.mud;

public class Player extends Entity {
    protected int cons, str, dex, spd;
    protected int money;
    protected Weapon equippedWeapon;
    protected Room currentRoom;

    public Player(String description, String name, int hp) {
        super(description, name, hp);
    }

    //metodo changeRoom
    public void changeRoom(String direction){
        currentRoom = currentRoom.adjacentRooms.get(direction);
    }

}
