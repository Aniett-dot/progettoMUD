package com.generation.hufflepuff.mud;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WorldMap {
    Map<Point, Room> roomsMap = new HashMap<>();
    List<Room> worldRooms = new ArrayList<>();


    public void initializeMap() {
        for (Room r : worldRooms) {
            putInWorldMap(r);
        }
    }

    public void putInWorldMap(Room room) {
        roomsMap.put(room.getCoordinates(), room);
    }

    public boolean shouldFight (){
        return Math.random() > 0.5;
    }
//    public Enemy lupo(){
//        Enemy lupo = new Enemy("Lupo", "Molto grande e morbido", 50, 6, 10, 100);
//        return lupo;
//    }
    public void makeRooms() {

        worldRooms.add(new Room(001, "Mercato", "Ti trovi nella piazza del mercato, è affollata e rumorosa, con un sacco di bancarelle", new Point(50, 50)));
        worldRooms.add(new Room(002, "Bottega del Fabbro", " Ti trovi nella bottega di un fabbro, piena di fuliggine e molto calda ", new Point(49, 50)));
        worldRooms.add(new Room(003, "Foresta", "Ti trovi in mezzo ad una selva oscura", new Point(51, 50),
                List.of(new Weapon("Spada", "Una spada molto figa", 10, 3, 100, 10),
                        new Weapon("Mazza", "Una mazza gigantesca", 10, 5, 100, 13))));
        worldRooms.add(new Room(004, "Castello ", "Ti trovi in castello sfarzoso e dalle mura scintillanti", new Point(50, 51),
                List.of(new Enemy("Lupo", "Molto grande e morbido", 50, 6, 10, 100)), shouldFight()));
        worldRooms.add(new Room(005,"Strada","Ti trovi su un sentiero desolato e battuto", new Point(50, 49),
                List.of(new Enemy("Bandito", "Senza un occhio e sembra avere cattive intenzioni", 100, 3, 10, 90),
                        new Enemy("Lupo", "Molto grande e morbido", 50, 6, 10, 300)),shouldFight()));


    }

}
