package com.generation.hufflepuff.mud;

public class Player extends Entity {
    protected int cons, str, dex, spd;
    protected int money;
    protected Weapon equippedWeapon;
    protected Room currentRoom;

    public Player(String description, String name, int hp) {
        super(description, name, hp);
        //da mettere le altre variabili
    }

    //metodo changeRoom
    public void changeRoom(String direction){
        currentRoom = currentRoom.adjacentRooms.get(direction);
        //sposta nella stanza nella direzione inserita
    }

}
