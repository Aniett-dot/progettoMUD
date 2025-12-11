package com.generation.hufflepuff.mud;

import java.util.Scanner;

public class InputHandler {
    static private Player p;
    static Scanner scanner = new Scanner(System.in);

    public InputHandler(Player p){
        InputHandler.p = p;
    }

    public static String readInput(){
        System.out.print("-> ");
        return scanner.nextLine();
    }

    public static String readInput(String message){
        System.out.print(message);
        return scanner.nextLine();
    }

    public static void selectPlayerAction(String input){
        String[] splitInput = input.split(" ");
        switch (splitInput[0].toUpperCase()){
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
        }
        selectPlayerAction(readInput());
    }
}
