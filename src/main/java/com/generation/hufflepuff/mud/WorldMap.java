package com.generation.hufflepuff.mud;

public class WorldMap {

    Room room1 = new Room(001, "Mercato", "Ti trovi nella piazza del mercato, è affollata e rumorosa, con un sacco di bancarelle");
    Room room2 = new Room(002, "Bottega del Fabbro", " Ti trovi nella bottega di un fabbro, piena di fuliggine e molto calda ");
    Room room3 = new Room(003, "Foresta", "Ti trovi in mezzo ad una selva oscura");
    Room room4 = new Room(004, "Castello ", "Ti trovi in castello sfarzoso e dalle mura scintillanti");

    public void initializeMap() {
        room1.adjacentRooms.put("NORTH", room4);
        room1.adjacentRooms.put("WEST", room2);
        room1.adjacentRooms.put("EAST", room3);
        room2.adjacentRooms.put("EAST", room1);
        room3.adjacentRooms.put("WEST", room1);
        room4.adjacentRooms.put("SOUTH", room1);
    }

    public Room getRoom1() {
        return room1;
    }

    public Room getRoom2() {
        return room2;
    }

    public Room getRoom4() {
        return room4;
    }

    public Room getRoom3() {
        return room3;
    }
}
