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

    public static void selectPlayerAction(String input){
        String[] splitInput = input.split(" ");
        switch (splitInput[0].toUpperCase()){
            case "M":
                p.changeRoom(splitInput[1].toUpperCase());
        }
    }
}
