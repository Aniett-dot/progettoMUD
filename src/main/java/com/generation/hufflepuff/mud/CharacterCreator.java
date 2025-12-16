package com.generation.hufflepuff.mud;

import java.awt.*;
import java.util.Scanner;

public class CharacterCreator {
    public static Player createCharacter(Room currentRoom, WorldMap worldmap) {
        int hp, atk, def, cons, str, dex, spd;
        String name = InputHandler.readInput("Che nome vuoi dare al tuo personaggio? ");
        String description = InputHandler.readInput("Inserisci una descrizione del tuo personaggio: ");
        String role = InputHandler.readInput("Di che ruolo è il tuo personaggio? ");
        switch (role) {
            case "Paladino":
                cons = 16;
                str = 14;
                dex = 10;
                break;
            case "Ladro":
                cons = 10;
                str = 12;
                dex = 18;
                break;
            case "Guerriero":
                cons = 14;
                str = 18;
                dex = 10;
                break;
            default:
                cons = 12;
                str = 12;
                dex = 12;
                break;
        }
        hp = 20 * cons;
        atk = 5 * str;
        def = 5 * cons;
        spd = 10 * dex;
        Player player = new Player(description, name, role, 100, currentRoom, worldmap);
        player.setHp(hp);
        player.setAtk(atk);
        player.setDef(def);
        player.setCons(cons);
        player.setStr(str);
        player.setDex(dex);
        player.setSpd(spd);
        return player;
    }
}
