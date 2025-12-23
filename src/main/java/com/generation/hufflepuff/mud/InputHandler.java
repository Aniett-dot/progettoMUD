package com.generation.hufflepuff.mud;

import java.util.List;
import java.util.Scanner;

public class InputHandler {
    static private Player p;
    static Scanner scanner = new Scanner(System.in);

    public InputHandler(Player p) {
        InputHandler.p = p;
    }

    public static String readInput() {
        System.out.print("-> ");
        return scanner.nextLine();
    }

    public static String readInput(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    public static void selectPlayerAction(String input) throws InterruptedException {
        String[] splitInput = input.split(" ");
        switch (splitInput[0].toUpperCase()) {
            case "M":
                p.changeRoom(splitInput[1].toUpperCase());
                break;
            case "P":
                if (p.pickObject(splitInput[1])) {
                    IO.println("Hai raccolto " + splitInput[1].toLowerCase());
                } else {
                    IO.println("Non hai potuto raccogliere " + splitInput[1].toLowerCase());
                }
                break;
            case "INVENTORY":
                IO.println(p.inventory.toString());
                break;
            case "E":
                if (p.getStandardInventory().getITEMS_MAP().get(splitInput[1]).getFirst() instanceof Equipable) {
                    ((Equipable) p.getStandardInventory().getITEMS_MAP().get(splitInput[1]).getFirst()).equip(p);
                    System.out.println("Hai equipaggiato " + splitInput[1]);
                } else {
                    System.out.println("Non hai potuto equipaggiare " + splitInput[1]);
                }
                break;
            case "INFO":
                System.out.println(p);
                break;
            case "A":
                List<Entity> entities = p.getCurrentRoom().getRoomEntities();

                int index = -1;
                for (int i = 0; i < entities.size(); i++) {
                    if (entities.get(i).getName().equalsIgnoreCase(splitInput[1])) {
                        index = i;
                        break;
                    }
                }

                if (index != -1 && entities.get(index) instanceof Enemy enemy) {
                    CombatHandler.fight(p, enemy);
                    entities.remove(enemy);
                } else {
                    System.out.println("Nessun nemico con quel nome nella stanza.");
                }
        }
        selectPlayerAction(readInput());
    }
}
