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
        try {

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
                    System.out.println("Il tuo inventario contiene: ");
                    IO.println(p.inventory.toString());
                    break;
                case "E":
                    Item item = p.getItemFromInventory(splitInput[1]);
                    if (item instanceof Equipable equipable) {
                        equipable.equip(p);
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
                    break;
                case "D":
                    if (p.getStandardInventory().getITEMS_MAP().containsKey(splitInput[1])) {
                        if (p.getStandardInventory().transfer(p.getCurrentRoom().inventory, p.getItemFromInventory(splitInput[1]))) {
                            if (p.equippedWeapon.equals(p.getItemFromInventory(splitInput[1]))) {
                                p.equippedWeapon = new Weapon("Pugni", " I tuoi pugni", 0, 0, 1000000, 0);
                            }
                            p.getStandardInventory().getITEMS_MAP().remove(splitInput[1]);
                            System.out.println("Hai droppato: " + splitInput[1]);
                        } else {
                            System.out.println("La stanza non puo' contenere piu' oggetti"); //raggiunto peso massimo(probabilmente)
                        }
                    }
            }
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Sei un pirla");
        }
        selectPlayerAction(readInput());
    }
}
