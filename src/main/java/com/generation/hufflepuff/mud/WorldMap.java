package com.generation.hufflepuff.mud;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WorldMap implements EnemyBuilder, WeaponBuilder {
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

    public void makeRooms() {

        worldRooms.add(new Room(worldRooms.size(), "Mercato", "Ti trovi nella piazza del mercato, è affollata e rumorosa, con un sacco di bancarelle", new Point(50, 50)));
        worldRooms.add(new Room(worldRooms.size(), "Bottega del Fabbro", " Ti trovi nella bottega di un fabbro, piena di fuliggine e molto calda ", new Point(49, 50)));
        worldRooms.add(new Room(worldRooms.size(), "Foresta", "Ti trovi in mezzo ad una selva oscura", new Point(51, 50),
                List.of(createSword(), createMace()),
                List.of(createBandit()),shouldFight()));
        worldRooms.add(new Room(worldRooms.size(), "Castello ", "Ti trovi in castello sfarzoso e dalle mura scintillanti", new Point(50, 51),
                List.of(createAssassin()), shouldFight()));
        worldRooms.add(new Room(worldRooms.size(),"Strada","Ti trovi su un sentiero desolato e battuto", new Point(50, 49),
                List.of(createBandit(), createWolf()),shouldFight()));

    }
}
