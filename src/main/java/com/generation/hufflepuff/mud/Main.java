package com.generation.hufflepuff.mud;

public class Main {
    public static void main(String[] args){

        WorldMap worldMap = new WorldMap();
        worldMap.initializeMap();
        Player player = new Player("Uomo possente e peloso", "Bob", 12000);
        InputHandler inputHandler = new InputHandler(player);
        player.setCurrentRoom(worldMap.getRoom1());
        player.getCurrentRoom().enterRoom();
        InputHandler.selectPlayerAction(InputHandler.readInput());


    }

}

