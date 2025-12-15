package com.generation.hufflepuff.mud;

import java.awt.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        WorldMap worldMap = new WorldMap();
        worldMap.makeRooms();
        worldMap.initializeMap();
//        Player player = new Player("Uomo possente e peloso", "Bob", 12000, worldMap.roomsMap.get(new Point(50, 50)), worldMap);
        Player player = CharacterCreator.createCharacter(worldMap.roomsMap.get(new Point(50, 50)), worldMap);
        InputHandler inputHandler = new InputHandler(player);
        player.getCurrentRoom().enterRoom(player);
        InputHandler.selectPlayerAction(InputHandler.readInput());
    }
}

